package org.example.pageObjects;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class HomePageObjects {

    SelenideElement inventoryList = $("#inventory_container");
    SelenideElement burgerButton = $("#react-burger-menu-btn");
    SelenideElement footer = $(By.className("footer"));

    public void isHomePage(){
        inventoryList.shouldBe(visible);
        burgerButton.shouldBe(visible);
        footer.shouldBe(visible);

    }
}
