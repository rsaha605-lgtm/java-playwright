package listeners;

public class TestListener package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import pages.BaseClass;
import utils.ExtentManager;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Base64;

/*
 * A TestNG LISTENER "listens" to every test and reacts automatically:
 *
 * onTestStart -> add the test to the HTML report
 * onTestSuccess -> mark it PASSED
 * onTestFailure -> mark it FAILED + take a screenshot
 * onTestSkipped -> mark it SKIPPED
 * onFinish -> write the HTML report to disk
 *
 * The test classes don't need any reporting code. They only add
 * @Listeners(TestListener.class)
 * above the class.
 */{
}

@Override
public void onTestSuccess(ITestResult result) {
    Object currentTest;
    currentTest.pass("Test passed");
}

@Override
public void onTestFailure(ITestResult result) {
    currentTest.fail(result.getThrowable());

// Take a screenshot if the test has a browser page
    Page page = getPage(result);
    if (page == null) {
        return; // e.g. API tests have no browser
    }

    try {
        Path file = Paths.get("screenshots", result.getName() + "_" + System.currentTimeMillis() + ".png");
        byte[] image = page.screenshot(new Page.ScreenshotOptions().setPath(file).setFullPage(true));
        log.error("Screenshot saved: " + file);

// Put the picture INSIDE the HTML report (as Base64 text)
        String base64 = Base64.getEncoder().encodeToString(image);
        currentTest.fail("Screenshot at the moment of failure",
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
    } catch (Exception e) {
        log.warn("Could not take a screenshot: " + e.getMessage());
    }
}