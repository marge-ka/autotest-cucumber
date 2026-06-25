package steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Тогда;
import pages.LoginPage;

import static com.codeborne.selenide.Selenide.*;

public class AuthSteps {

    private final LoginPage loginPage = new LoginPage();

    @Дано("пользователь находится на странице авторизации")
    public void openAuthPage() {
        open("/");
        loginPage.openAccountMenu();
    }

    @Когда("пользователь вводит логин {string} и пароль {string}")
    public void enterCredentials(String login, String password) {
        loginPage.enterCredentials(login, password);
    }

    @И("пользователь нажимает кнопку {string}")
    public void clickButton(String buttonText) {
        loginPage.clickLoginButton();
    }


    @Тогда("система должна отобразить сообщение {string}")
    public void verifyMessage(String expectedText) {
        if ($(".woocommerce-error").isDisplayed()) {
            loginPage.verifyErrorMessage(expectedText);
        } else {
            loginPage.verifySuccessMessage(expectedText);
        }
    }
}








