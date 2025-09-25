package com.automation.base;

import com.automation.pages.LoginPage;

public class BaseTest extends BaseSetup {

    public static LoginPage loginPage;

    public void setUpPageObjects() {
        loginPage = new LoginPage(driver);
    }
}
