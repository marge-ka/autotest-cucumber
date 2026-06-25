package pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {

    public void openAccountMenu() {
        $(".account").click();
    }

    public void enterCredentials(String username, String password) {
        $("#username").setValue(username);
        $("#password").setValue(password);
    }

    public void clickLoginButton() {
        $("[name='login']").click();
    }

    public void verifySuccessMessage(String expectedText) {
        $x("//p[contains(text(),'Привет')]").shouldHave(text(expectedText));
    }

    public void verifyErrorMessage(String expectedText) {
        $(".woocommerce-error").shouldHave(text(expectedText));
    }
}