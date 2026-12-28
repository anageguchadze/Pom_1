package org.example.Tests;

import org.example.Base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    public void performanceGlitchUserLogin(){

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("performance_glitch_user", "secret_sauce");
    }

}
