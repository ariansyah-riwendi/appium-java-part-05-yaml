package com.automation.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {

    private final Properties globalConfig = new Properties();
    private final Properties androidConfig = new Properties();
    private final Properties iosConfig = new Properties();

    public ConfigLoader() throws IOException {
        // Load global config
        globalConfig.load(new FileInputStream("src/test/resources/config.properties"));

        // Load Android-specific config
        androidConfig.load(new FileInputStream("src/test/resources/android.properties"));

        // Load iOS-specific config
        iosConfig.load(new FileInputStream("src/test/resources/ios.properties"));
    }

    // Getter untuk global config
    public Properties getGlobalConfig() {
        return globalConfig;
    }

    // Getter untuk platform-specific config
    public Properties getPlatformConfig(String platform) {
        if (platform.equalsIgnoreCase("Android")) {
            return androidConfig;
        } else if (platform.equalsIgnoreCase("iOS")) {
            return iosConfig;
        } else {
            throw new IllegalArgumentException("Platform not supported: " + platform);
        }
    }
}
