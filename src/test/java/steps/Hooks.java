package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.Configuration;

public class Hooks {

    @Before
    public void setup() {
        Configuration.baseUrl = "https://intershop5.skillbox.ru/my-account/";
        Configuration.browser = "chrome";
        Configuration.headless = false;

        Configuration.timeout = 10000;
        Configuration.screenshots = true;
        Configuration.savePageSource = false;
    }

    @After
    public void tearDown() {
        try {
            Selenide.clearBrowserCookies();
            Selenide.clearBrowserLocalStorage();
        } catch (Exception e) {
        }
        Selenide.closeWebDriver();
    }
}