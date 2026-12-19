package api;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import sun.awt.windows.WPathGraphics;

import java.util.HashMap;

public class ApiBaseTest
{package api;

import com.microsoft.playwright.*;
import org.testng.annotations.BeforeClass;
import java.util.HashMap;

    public class ApiBaseTest<Playwright> {

        protected Playwright playwright;
        protected APIRequestContext request;

        @BeforeClass
        public void setUpApi() {

            WPathGraphics Playwright;
            playwright = Playwright.create();

            HashMap<String, String> headers = new HashMap<>();

            headers.put("Content-Type", "application/json");
            headers.put("Accept", "application/json");
}

        @AfterClass
        public void tearDownApi() {
// Close everything when all tests in the class are finished
            if (request != null) {
                request.dispose();
            }
            if (playwright != null) {
                playwright.close();
            }
        }
