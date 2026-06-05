package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.CareersPage;
import Pages.HomePage;
import Pages.JobDetailsPage;

public class LabCorpJobSearchTest extends BaseClass {

    @Test
    public void verifyLabCorpJobPosting() {

        HomePage home = new HomePage(driver);

        CareersPage careers = new CareersPage(driver);

        JobDetailsPage job = new JobDetailsPage(driver);

        home.clickCareers();

        careers.searchJob("Application Developer");

        careers.selectJob();

        String title = job.getJobTitle();

        String location = job.getJobLocation();

        String jobId = job.getJobId();

        Assert.assertFalse(title.isEmpty());

        Assert.assertFalse(location.isEmpty());

        Assert.assertFalse(jobId.isEmpty());

        Assert.assertTrue(driver.getPageSource()
                .contains("Labcorp"));

        Assert.assertTrue(driver.getPageSource()
                .contains("Responsibilities"));

        Assert.assertTrue(driver.getPageSource()
                .contains("Requirements"));

        job.clickApplyNow();

        Assert.assertTrue(driver.getPageSource()
                .contains(title));

        Assert.assertTrue(driver.getPageSource()
                .contains(jobId));

        Assert.assertTrue(driver.getPageSource()
                .contains(location));

        job.returnToSearch();
    }
}