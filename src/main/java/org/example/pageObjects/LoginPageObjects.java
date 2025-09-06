package org.example.pageObjects;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;

public class LoginPageObjects {

    private final SelenideElement usernameInput = $("#user-name");
    private final SelenideElement passwordInput = $("#password");
    private final SelenideElement loginButton   = $("#login-button");

    public void verifyOnLoginPage() {
        usernameInput.shouldBe(visible);
        passwordInput.shouldBe(visible);
        loginButton.shouldBe(visible);
    }

    public void enterLoginData(String username, String password){
        usernameInput.setValue(username);
        passwordInput.setValue(password);
    }

    public void clickButton(){
        loginButton.click();
    }

    public void loginProcess(String username, String password){
        enterLoginData(username, password);
        clickButton();
    }
}
