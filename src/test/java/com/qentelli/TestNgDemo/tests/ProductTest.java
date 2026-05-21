package com.qentelli.TestNgDemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.TestNgDemo.base.BaseTest;
import com.qentelli.TestNgDemo.pages.LoginPage;
import com.qentelli.TestNgDemo.pages.ProductsPage;
import com.qentelli.TestNgDemo.utils.ConfigReader;

public class ProductTest extends BaseTest {

    @Test
    public void verifyAddToCart() {

        LoginPage loginPage =
                new LoginPage(driver);

        String username =
                ConfigReader.getProperty(
                        "username");

        String password =
                ConfigReader.getProperty(
                        "password");

        loginPage.login(
                username,
                password);

        ProductsPage productPage =
                new ProductsPage(driver);

        Assert.assertEquals(
                productPage.getProductsTitle(),
                "Products");

        System.out.println(
                "Login Successful");

        productPage.clickAddToCart();

        System.out.println(
                "Clicked Add To Cart");

        Assert.assertEquals(
                productPage.getCartCount(),
                "1");

        System.out.println(
                "Product Added Successfully");
    }
}