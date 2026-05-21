package com.qentelli.TestNgDemo.base;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qentelli.TestNgDemo.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public static WebDriver driver;

    @BeforeMethod
    public void setup() {

        ConfigReader.loadConfig();

        String browser = ConfigReader.getProperty("browser");

        String url =ConfigReader.getProperty("url");

        int implicitWait =Integer.parseInt(ConfigReader.getProperty("implicitwait"));

        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager .chromedriver() .setup();

            ChromeOptions options =  new ChromeOptions();

            options.addArguments("--disable-notifications");

            options.setExperimentalOption(  "prefs",
                    new HashMap<String, Object>() {{

                        put(
                          "credentials_enable_service",
                          false);

                        put(
                          "profile.password_manager_enabled",
                          false);
                    }});

            driver =new ChromeDriver(options);
        }

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(implicitWait));
        driver.get(url);

        System.out.println(
                "Browser launched successfully");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            System.out.println(
                    "Browser closed");
        }
    }
}