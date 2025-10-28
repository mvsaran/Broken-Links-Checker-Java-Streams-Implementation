package brokenlinks;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class usingStream {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        
        try {
            driver.get("https://www.naukri.com/");
            driver.manage().window().maximize();

            // Get all links using stream
            List<WebElement> links = driver.findElements(By.tagName("a"));
            System.out.println("No of links are: " + links.size());

            // Extract and filter URLs using stream
            List<String> urlList = links.stream()
                .map(e -> e.getAttribute("href"))
                .filter(url -> url != null && !url.trim().isEmpty() && url.startsWith("http"))
                .collect(Collectors.toList());

            System.out.println("Total valid URLs to check: " + urlList.size());
            System.out.println("\nChecking links with Stream...\n");

            // Start timing
            long startTime = System.currentTimeMillis();
            
            // Check all links using sequential stream
            urlList.stream().forEach(usingStream::checkBrokenLink);
            
            long endTime = System.currentTimeMillis();
            
            System.out.println("\n========================================");
            System.out.println("✓ All links checked!");
            System.out.println("Total time taken: " + (endTime - startTime) / 1000.0 + " seconds");
            System.out.println("========================================\n");

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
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
            
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.setReadTimeout(3000);
            httpURLConnection.setRequestMethod("HEAD");
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
            
            httpURLConnection.connect();

            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 400) {
                System.out.println(linkUrl + " ❌ " + responseCode);
            } else {
                System.out.println(linkUrl + " ✅ " + responseCode);
            }
            
        } catch (Exception e) {
            System.out.println(linkUrl + " ⚠️ " + e.getMessage());
        } finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }
}