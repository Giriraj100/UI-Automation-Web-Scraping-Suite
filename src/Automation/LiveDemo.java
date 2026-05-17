package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class LiveDemo {

    public static void main(String[] args) {
        // 1. Initialize Driver
        WebDriver driver = new ChromeDriver();
        
        // 2. Set an Implicit Wait (Wait up to 10 seconds for elements to appear)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        try {
            // 3. Open Website
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // 4. Using 'ID' Selector to Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // 5. Using 'CSS Selector' to find the first product and add to cart
            // This selects a button inside a specific div class
            driver.findElement(By.cssSelector(".inventory_item:nth-child(1) button")).click();

            // 6. Using 'Class Name' to check the shopping cart badge
            WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
            System.out.println("Items in cart: " + cartBadge.getText());

            // 7. Using 'XPath' to click the cart icon
            driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();

            // 8. Verification
            String currentUrl = driver.getCurrentUrl();
            if(currentUrl.contains("cart.html")) {
                System.out.println("Navigation Success: Currently on the Cart page.");
            }

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            // 9. Close the session
            System.out.println("Execution finished. Closing browser...");
            driver.quit();
        }
    }
}