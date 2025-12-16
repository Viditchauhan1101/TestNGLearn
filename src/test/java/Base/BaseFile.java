package Base;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;

public class BaseFile {
    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        //new change
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public void getSS() throws IOException {
        File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        String CurrentTime = String.valueOf(System.currentTimeMillis());
        try {
            FileUtils.copyFile(src, new File("C:\\Users\\User\\Desktop\\autoSS\\ScreenShot_" + CurrentTime + ".png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

