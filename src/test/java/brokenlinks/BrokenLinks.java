package brokenlinks;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLinks {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        
        try {
            driver.get("https://www.naukri.com/");
            driver.manage().window().maximize();

            List<WebElement> links = driver.findElements(By.tagName("a"));
            System.out.println("No of links are: " + links.size());

            List<String> urlList = new ArrayList<>();
            for (WebElement e : links) {
                String url = e.getAttribute("href");
                if (url != null && !url.trim().isEmpty()) {
                    urlList.add(url);
                }
            }

            System.out.println("Total URLs to check: " + urlList.size());
            System.out.println("\nStarting link validation...\n");

            // Start timing
            long startTime = System.currentTimeMillis();

            // OPTION 1: Using CompletableFuture to properly wait for all tasks
            List<CompletableFuture<Void>> futures = urlList.stream()
                .map(url -> CompletableFuture.runAsync(() -> checkBrokenLink(url)))
                .collect(Collectors.toList());

            // Wait for ALL tasks to complete
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

            long endTime = System.currentTimeMillis();
            
            System.out.println("\n========================================");
            System.out.println("✓ All links checked!");
            System.out.println("Total time taken: " + (endTime - startTime) / 1000.0 + " seconds");
            System.out.println("========================================\n");

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Always close the browser
            System.out.println("Closing browser...");
            driver.quit();
            System.out.println("Browser closed successfully!");
        }
    }

    public static void checkBrokenLink(String linkUrl) {
        HttpURLConnection httpURLConnection = null;
        try {
            URI uri = new URI(linkUrl);
            httpURLConnection = (HttpURLConnection) uri.toURL().openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setRequestMethod("HEAD");
            httpURLConnection.connect();

            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 400) {
                System.out.println(linkUrl + " ❌ " + responseCode + " - " + httpURLConnection.getResponseMessage());
            } else {
                System.out.println(linkUrl + " ✅ " + responseCode + " - " + httpURLConnection.getResponseMessage());
            }
            
        } catch (Exception e) {
            System.out.println(linkUrl + " ⚠️ Exception: " + e.getMessage());
        } finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }
}