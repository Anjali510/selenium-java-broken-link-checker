import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class BrokenLinkChecker {
    private static final String WEBSITE_URL = "https://www.trajectormedical.com/";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get(WEBSITE_URL);
            List<WebElement> anchors = driver.findElements(By.tagName("a"));
            Set<String> uniqueUrls = new LinkedHashSet<>();

            for (WebElement anchor : anchors) {
                String href = anchor.getAttribute("href");
                if (href != null && !href.isBlank()) uniqueUrls.add(href);
            }

            System.out.println("Total unique links found: " + uniqueUrls.size());
            for (String linkUrl : uniqueUrls) checkLink(linkUrl);
        } finally {
            driver.quit();
        }
    }


    private static void checkLink(String linkUrl) {
        if (!linkUrl.startsWith("http://") && !linkUrl.startsWith("https://")) {
            System.out.println("SKIPPED: " + linkUrl);
            return;
        }

        HttpURLConnection connection = null;
        try {
            URL url = URI.create(linkUrl).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("HEAD");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            connection.setInstanceFollowRedirects(true);
            int statusCode = connection.getResponseCode();

            // Retry as GET when the server does not support HEAD.
            if (statusCode == 405 || statusCode == 501) {
                connection.disconnect();
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.setInstanceFollowRedirects(true);
                statusCode = connection.getResponseCode();
            }

            if (statusCode >= 400) {
                System.out.println("BROKEN: " + linkUrl + " | Status: " + statusCode);
            } else {
                System.out.println("VALID: " + linkUrl + " | Status: " + statusCode);
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + linkUrl + " | " + e.getMessage());
        } finally {
            if (connection != null) connection.disconnect();
        }
    }
}
