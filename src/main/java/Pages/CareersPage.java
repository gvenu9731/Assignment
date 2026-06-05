package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CareersPage {

    WebDriver driver;

    public CareersPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchJob(String jobName) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement searchBox =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[contains(@placeholder,'Search job title')]")));

        searchBox.clear();

        searchBox.sendKeys(jobName);

        searchBox.sendKeys(Keys.ENTER);
    }

    public void selectJob() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement jobLink =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("(//a[contains(@href,'job')])[1]")));

        jobLink.click();
    }
}