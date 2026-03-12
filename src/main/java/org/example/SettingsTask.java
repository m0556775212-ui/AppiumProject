package org.example;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URL;

enum SettingsMenu {
    SYSTEM("System"),
    ABOUT("About emulated device");

    private String value;
    SettingsMenu(String value) { this.value = value; }
    public String getValue() { return value; }
}

public class SettingsTask {
    public static void main(String[] args) throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "android");
        caps.setCapability("appium:deviceName", "emulator-5554");
        caps.setCapability("appium:appPackage", "com.android.settings");
        caps.setCapability("appium:appActivity", ".Settings");
        caps.setCapability("appium:automationName", "UiAutomator2");

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

        // 3. גלול עד System ולחץ (שימוש ב-UI Automator Selector לחיפוש טקסט)
        String systemText = SettingsMenu.SYSTEM.getValue();
        driver.findElement(By.xpath("//*[@text='" + systemText + "']")).click();

        // 4. בתפריט שנפתח לחץ על About
        String aboutText = SettingsMenu.ABOUT.getValue();
        driver.findElement(By.xpath("//*[@text='" + aboutText + "']")).click();

        // 5. ודא שעלה דף About
        boolean isDisplaying = driver.findElement(By.xpath("//*[@text='" + aboutText + "']")).isDisplayed();
        if(isDisplaying) System.out.println("הגענו לדף About בהצלחה!");

        driver.quit();
    }
}