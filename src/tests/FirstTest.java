package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTest {

    @Test
    public void openGoogle() {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Project\\lib\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");
        driver.manage().window().maximize();

        try {
            Thread.sleep(5000);
        } catch (Exception e) {}

        driver.quit();
    }
}
