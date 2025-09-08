package testCases;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import org.apache.commons.io.FileUtils;

public class TestBase {

    public static WebDriver driver= null;
    public Properties p;

    @BeforeClass
    public void setUp() throws IOException {
        p = new Properties();
        FileReader fileReader = new FileReader("src//main//resources//config.properties");
        p.load(fileReader);

        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("applicationURL"));
        driver.manage().window().maximize();
    }

    public String captureScreen(String tname) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);

        // Save to screenshots folder
        String folderPath = System.getProperty("user.dir") + "\\screenshot\\";
        String fileName = tname + "_" + timeStamp + ".png";
        File targetFile = new File(folderPath + fileName);

        try {
            FileUtils.copyFile(sourceFile, targetFile);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Return relative path for use in Extent report
        return "./screenshot/" + fileName;
    }

}
