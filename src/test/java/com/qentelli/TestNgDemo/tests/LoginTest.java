package com.qentelli.TestNgDemo.tests;
 
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
 
import com.qentelli.TestNgDemo.base.BaseTest;
import com.qentelli.TestNgDemo.pages.LoginPage;
 
import com.qentelli.TestNgDemo.utils.ExcelReader;
import com.qentelli.TestNgDemo.utils.ScreenshotUtils;
 
public class LoginTest extends BaseTest {
 
    @DataProvider(name = "loginData")
    public Object[][] getData() {
 
        return ExcelReader.getExcelData(
                "LoginData");
    }
 
    @Test(dataProvider = "loginData")
    public void verifyLogin(
            String username,
            String password,
            String expectedResult) {
 
        LoginPage loginPage =
                new LoginPage(driver);
 
        loginPage.login(
                username,
                password);
 
        if (expectedResult
                .equalsIgnoreCase(
                        "valid")) {
 
            Assert.assertEquals(
                    loginPage.getProductsTitle(),
                    "Products",
                    "Login Failed");
 
            System.out.println(
                    "Valid Login Passed");
        }
 
        else {
 
        	ScreenshotUtils.captureScreenshot(
        	        driver,
        	        "Invalid_" + username);
 
            Assert.assertTrue(
                    loginPage.getErrorMessage()
                             .contains(
                                     "Epic sadface"),
                    "Invalid Login Error Message Not Displayed");
 
            System.out.println(
                    "Invalid Login Verified");
        }
    }
}