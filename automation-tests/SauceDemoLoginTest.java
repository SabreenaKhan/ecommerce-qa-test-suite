import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemoLoginTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            // Navigate to SauceDemo
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // Locate elements and perform actions
            WebElement usernameInput = driver.findElement(By.id("user-name"));
            WebElement passwordInput = driver.findElement(By.id("password"));
            WebElement loginButton = driver.findElement(By.id("login-button"));

            usernameInput.sendKeys("standard_user");
            passwordInput.sendKeys("secret_sauce");
            loginButton.click();

            // Assertion Check: Verify redirect to Inventory page
            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("inventory.html")) {
                System.out.println("Test PASSED: Successfully logged in and redirected.");
            } else {
                System.out.println("Test FAILED: Login redirection failed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
