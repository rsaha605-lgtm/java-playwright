import jdk.internal.io.JdkConsoleImpl;

import java.nio.file.Paths;

public class MainClass {
    public static void main(String[] args) {
        /** DataType variableName = valueOfTheVaRIABLE;
         * RULE-1: Inside a method, constructor, or block
         */
        String city = "Boston"; //can contain any character.
        int num = 20; //whole number - negative/positive
        double price = 40.1; //it can contain only decimal values
        boolean isSaturday = false; //can contain true

        Class2 class2 = new Class2(); //create object/variable of the class2: instance variable
        Class3 class3 = new Class3();

        class3.methodFromClass3();
        class3.anotherMethod();

        class2.addNumbers(3,5);
        class2.printNames();
        class2.functionName(); //what's the difference between static and non-static method

    }
}

public void setUp() {
    playwright = Playwright.create();
    browser = playwright.chromium()
            .launch(new BrowserType.LaunchOptions()
                    .setHeadless(false) // Headed - you will be able to see the browser
                    .setSlowMo(2000)
            );
// introduce playwright tracing- screenshot of our test execution -snaphot of everything while test is run

    context = browser.newContext();
    context.tracing().start( new Tracing.StartOptions()
            .setScreenshots(true)
            .setSnapshots(true));

    blockAds(); // must run BEFORE the page is created
    page = context.newPage(); // tab, created from the ad-blocking context
}

public void tearDown(ITestResult result) {
    if (context != null) {
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("traces/" + result.getName() + ".zip")));
        context.close();
    }
    if (browser != null) browser.close();
    JdkConsoleImpl.LineReader playwright;
    if (playwright != null) playwright.close();
}

import org.testng.ITestResult;
