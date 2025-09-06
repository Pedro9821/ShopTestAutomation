package steps;

import io.cucumber.java.en.Given;
import org.example.pageObjects.HomePageObjects;
import org.example.pageObjects.LoginPageObjects;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.hamcrest.MatcherAssert.assertThat;

public class CorrectLoginSteps {

    LoginPageObjects loginPageObjects = new LoginPageObjects();
    HomePageObjects homePageObjects = new HomePageObjects();
    @Given("Użytkownik jest na stronie logowania")
    public void userIsOnLoginPage() {
        open("https://www.saucedemo.com");
        loginPageObjects.verifyOnLoginPage();
    }

    @Given("Użytkownik wprowadza poprawne {string} oraz {string} dane i wciska logowanie")
    public void userInputLoginDateAndLogin(String username, String password) {
        loginPageObjects.loginProcess(username, password);
    }

    @Given("Użytkownik zostaje przekierowany na stronę główną sklepu")
    public void userIsForwardingToMainPage() {
        homePageObjects.isHomePage();
    }
}
