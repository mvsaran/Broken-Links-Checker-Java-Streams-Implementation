package brokenlinks;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sequentialStream {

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
            System.out.println("\n=== Testing with Sequential Stream ===\n");

            // SEQUENTIAL STREAM
            long startTime1 = System.currentTimeMillis();
            
            urlList.stream().forEach(sequentialStream::checkBrokenLink);
            
            long endTime1 = System.currentTimeMillis();
            System.out.println("\n✓ Sequential Stream - Time taken: " + (endTime1 - startTime1) / 1000.0 + " seconds");

            
            System.out.println("\n=== Testing with Parallel Stream ===\n");
            
            // PARALLEL STREAM - This will wait for all threads to complete
            long startTime2 = System.currentTimeMillis();
            
            // Using forEach on parallel stream - it WILL wait for completion
            urlList.parallelStream().forEach(sequentialStream::checkBrokenLink);
            
            long endTime2 = System.currentTimeMillis();
            System.out.println("\n✓ Parallel Stream - Time taken: " + (endTime2 - startTime2) / 1000.0 + " seconds");

            
            // Bonus: Show the difference
            System.out.println("\n========================================");
            System.out.println("Performance Comparison:");
            System.out.println("Sequential: " + (endTime1 - startTime1) / 1000.0 + " seconds");
            System.out.println("Parallel: " + (endTime2 - startTime2) / 1000.0 + " seconds");
            System.out.println("Speedup: " + String.format("%.2fx", (double)(endTime1 - startTime1) / (endTime2 - startTime2)));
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