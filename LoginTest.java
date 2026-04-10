import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("Browser Launched Successfully");
    }

    @BeforeMethod
    public void openApplication() {
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("Application Opened");
    }

    @Test(priority = 1)
    public void validLoginTest() {
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));

        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        loginBtn.click();

        WebElement successMsg = driver.findElement(By.id("flash"));
        Assert.assertTrue(successMsg.getText().contains("You logged into a secure area!"));

        System.out.println("Valid Login Test Passed");
    }

    @Test(priority = 2)
    public void invalidLoginTest() {
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));

        username.sendKeys("wronguser");
        password.sendKeys("wrongpass");
        loginBtn.click();

        WebElement errorMsg = driver.findElement(By.id("flash"));
        Assert.assertTrue(errorMsg.getText().contains("Your username is invalid!"));

        System.out.println("Invalid Login Test Passed");
    }

    @Test(priority = 3)
    public void emptyFieldsTest() {
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));
        loginBtn.click();

        WebElement errorMsg = driver.findElement(By.id("flash"));
        Assert.assertTrue(errorMsg.getText().contains("Your username is invalid!"));

        System.out.println("Empty Fields Test Passed");
    }

    @AfterMethod
    public void logoutIfLoggedIn() {
        try {
            WebElement logoutBtn = driver.findElement(By.linkText("Logout"));
            logoutBtn.click();
            System.out.println("Logged Out Successfully");
        } catch (Exception e) {
            System.out.println("Logout not required");
        }
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        System.out.println("Browser Closed");
    }
}