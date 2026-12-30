package org.example.Tests;

import org.example.Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
@Test(description = "simple login")
    public void validLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);

        String actualTitle = inventoryPage.getTitle();
        String expectedTiTle = "Products";
        Assert.assertEquals(actualTitle, expectedTiTle);

        boolean isUrl = driver.getCurrentUrl().contains("inventory.html");
        Assert.assertTrue(isUrl);
    }
}
