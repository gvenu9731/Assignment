package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCareers() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        try {

            WebElement cookie =
                    driver.findElement(By.xpath(
                            "//button[contains(text(),'Accept')]"));

            cookie.click();

        } catch (Exception e) {

            System.out.println("No cookie popup");
        }

        WebElement careers =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.linkText("Careers")));

        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].click();", careers);

        for(String window : driver.getWindowHandles()) {

            driver.switchTo().window(window);
        }

        System.out.println(driver.getCurrentUrl());
    }
}