package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JobDetailsPage {

    WebDriver driver;

    public JobDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getJobTitle() {

        return driver.findElement(
                By.tagName("h1")).getText();
    }

    public String getJobLocation() {

        return driver.findElement(
                By.xpath("//*[contains(text(),'Location')]"))
                .getText();
    }

    public String getJobId() {

        return driver.findElement(
                By.xpath("//*[contains(text(),'Job ID')]"))
                .getText();
    }

    public void clickApplyNow() {

        driver.findElement(
                By.xpath("//a[contains(text(),'Apply Now')]"))
                .click();
    }

    public void returnToSearch() {

        driver.navigate().back();
    }
}