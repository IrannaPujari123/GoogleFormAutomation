package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    @Test
    void testCase01() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

       WebElement txtName = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'k3kHxc')]//input")));

        System.out.println("Wait 1");
        Thread.sleep(3000);
        Wrappers.enterText(txtName, "Crio Learner");

        WebElement txtPracticeAutomation = driver.findElement(By.xpath("//textarea"));
        String practiceAutomationText = "I want to be the best QA Engineer! ";

        String timestamp = Wrappers.getEpochimeAsString();
        System.out.println("Wait 2");
        Thread.sleep(3000);
        Wrappers.enterText(txtPracticeAutomation, practiceAutomationText + "" + timestamp);

        System.out.println("Wait 3");
        Thread.sleep(3000);
        Wrappers.redioButton(driver, "0 - 2");

        System.out.println("Wait 4");
        Thread.sleep(3000);
        Wrappers.checkBox(driver, "Selenium");

        WebElement clickdropdown = driver
                .findElement(By.xpath("//div[contains(@class,'DEh1R')]"));

        System.out.println("Wait 5");
        Thread.sleep(3000);
        Wrappers.clickOnElement(driver, clickdropdown);

         List<WebElement> dropDownList1 = driver
                 .findElements(By.xpath("//div[contains(@class,'ncFHed')]//span[not(contains(text(),'Choose'))]"));
         System.out.println("Wait 6");
         Thread.sleep(5000);
         Wrappers.dropdownClickByLoop(dropDownList1, "Mr");

       // Wrappers.dropDownClick(driver, "Mr");

        WebElement dateInputBox = driver.findElement(By.xpath("//div[@class='A6uyJd']//input"));
        String sevenDaysAgoDate = Wrappers.getDateSevenDaysAgo(7);
        System.out.println("Wait 7");
        Thread.sleep(3000);
        Wrappers.enterText(dateInputBox, sevenDaysAgoDate);

        WebElement hourElement = driver.findElement(By.xpath("//input[@aria-label='Hour']"));
        WebElement minuteElement = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        WebElement submitButton = driver.findElement(By.xpath("//div[@class='lRwqcd']/div"));

        Wrappers.enterText(hourElement, "07");
        Wrappers.enterText(minuteElement, "30");
        Wrappers.clickOnElement(driver, submitButton);

        System.out.println("Wait 8");
        Thread.sleep(5000);
        WebElement successMassage = driver
                .findElement(By.xpath("//div[contains(text(),'Thanks for your response,')]"));
        

        if (successMassage.getText().contains("Thanks for your response")) {
            System.out.println(successMassage.getText());
        }

    }

    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.get(
                "https://docs.google.com/forms/u/0/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/formResponse");
    }

    @AfterTest
    public void endTest() {
       // driver.close();
        driver.quit();

    }
}