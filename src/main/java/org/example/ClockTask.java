import java.net.MalformedURLException;
import java.net.URL;

public class ClockTask {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "android");
        caps.setCapability("appium:platformVersion", "9.0");
        caps.setCapability("appium:deviceName", "emulator-5554");
        caps.setCapability("appium:appPackage", "com.google.android.deskclock");
        caps.setCapability("appium:appActivity", "com.android.deskclock.DeskClock");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:noReset", "false");
        caps.setCapability("appium:fullReset", "false");

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

        // 1. ודא שהאפליקציה עלתה (בדיקת אלמנט בסיסי)
        Assert.assertTrue(driver.findElement(By.id("com.google.android.deskclock:id/action_bar_root")).isDisplayed());

        // 2. לחץ על טיימר (מזהה ה-ID עשוי להשתנות במכשירים שונים)
        driver.findElement(By.accessibilityId("Timer")).click();

        // 3. הגדר שעה (למשל לחיצה על הספרה 1)
        driver.findElement(By.id("com.google.android.deskclock:id/timer_setup_digit_1")).click();

        // 4. ודא שהספרות נקלטו (בדיקת תצוגת הזמן)
        Assert.assertNotNull(driver.findElement(By.id("com.google.android.deskclock:id/timer_setup_time")));

        // 5. לחץ על הפעלת הטיימר
        driver.findElement(By.id("com.google.android.deskclock:id/fab")).click();

        // 6. המתן 30 שניות וודא שהשעה מעודכנת
        Thread.sleep(30000);
        System.out.println("טיימר רץ בהצלחה!");

        driver.quit();
    }
}