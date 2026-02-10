package tests;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class saucedemo {

    @Test
    public void fullEcommerceFlow() throws Exception {

        // ✅ ChromeDriver Path
        System.setProperty("webdriver.chrome.driver",
                "C:\\drivers\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // ✅ LOGIN
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();
        Thread.sleep(26);

        // ✅ VALIDATE LOGIN
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        // ✅ ADD PRODUCT TO CART
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        // ✅ OPEN CART
        driver.findElement(By.className("shopping_cart_link")).click();

        // ✅ CART VALIDATION
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name")));

        String productName = driver.findElement(By.className("inventory_item_name")).getText();
        System.out.println("Product in Cart: " + productName);

        // ✅ SCREENSHOT
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("cart_screenshot.png");
        Files.copy(src, dest);

        System.out.println("Screenshot saved: cart_screenshot.png");

        Thread.sleep(3000);
        driver.quit();
    }
}
