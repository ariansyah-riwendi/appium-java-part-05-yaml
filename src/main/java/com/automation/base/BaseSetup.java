package com.automation.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.URI;
import java.time.Duration;
import java.util.Properties;

public class BaseSetup {

    protected AppiumDriver driver;
    protected ConfigLoader configLoader;

    public void setUp() throws Exception {
        configLoader = new ConfigLoader();
        Properties global = configLoader.getGlobalConfig();
        String platform = global.getProperty("platform");
        Properties platformConfig = configLoader.getPlatformConfig(platform);

        String serverUrl = global.getProperty("appium.server");
        int waitTime = Integer.parseInt(global.getProperty("implicit.wait"));
        boolean noReset = Boolean.parseBoolean(global.getProperty("noReset"));

        if (platform.equalsIgnoreCase("Android")) {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setPlatformName(platform)
                    .setUdid(platformConfig.getProperty("udid"))
                    .setAppPackage(platformConfig.getProperty("appPackage"))
                    .setAppActivity(platformConfig.getProperty("appActivity"))
                    .setNoReset(noReset)
                    .setAutoGrantPermissions(Boolean.parseBoolean(platformConfig.getProperty("autoGrantPermissions")));

            driver = new AndroidDriver(new URI(serverUrl).toURL(), options);

        } else if (platform.equalsIgnoreCase("iOS")) {
            XCUITestOptions options = new XCUITestOptions()
                    .setPlatformName(platform)
                    .setUdid(platformConfig.getProperty("udid"))
                    .setBundleId(platformConfig.getProperty("bundleId"))
                    .setNoReset(noReset)
                    .setAutoAcceptAlerts(Boolean.parseBoolean(platformConfig.getProperty("autoAcceptAlerts")));

            driver = new IOSDriver(new URI(serverUrl).toURL(), options);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitTime));
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
