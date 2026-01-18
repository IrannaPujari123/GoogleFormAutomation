package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Wrappers {

    public static void enterText(WebElement element, String text) {
        try {
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void redioButton(ChromeDriver driver, String text) {
        try {
            WebElement element = driver
                    .findElement(By.xpath("//span[contains(@class,'OvPDhc') and contains(text(),'" + text + "')]"));
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void checkBox(ChromeDriver driver, String text) {
        try {
            WebElement element = driver
                    .findElement(By.xpath("//span[contains(@class,'n5vBHf') and contains(text(),'" + text + "')]"));
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void dropDownClick(ChromeDriver driver, String dropdownText) {
        try {
            WebElement element = driver
                    .findElement(By.xpath("//div[contains(@class,'QXL7Te')]//span[text()='" + dropdownText + "']"));
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void dropdownClickByLoop(List<WebElement> elements, String dropdownText1) {

        try {
            for (WebElement element : elements) {
                if (element.getText().contains(dropdownText1)) {
                    element.click();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void clickOnElement(ChromeDriver driver, WebElement element) {

        try {
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getDateSevenDaysAgo(int days) {
        // LocalDate currentDate = LocalDate.now();
        // LocalDate dateminus7days = currentDate.minusDays(day);
        // DateTimeFormatter formatter = DateTimeFormatter.ofPattern("mm/dd/yyyy");
        // String formatedDate = dateminus7days.format(formatter);
        // return formatedDate;

        LocalDate date = LocalDate.now().minusDays(days);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return date.format(formatter);
    }

    public static String getEpochimeAsString() {
        long epochTime = System.currentTimeMillis() / 1000;
        String epochTimeString = String.valueOf(epochTime);
        return epochTimeString;
    }

    public static boolean handleAlert(ChromeDriver driver) {
        boolean status = false;

        driver.switchTo().alert().dismiss();
        status = true;

        return status;

    }
}
