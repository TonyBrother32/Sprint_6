package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;


public class OrderTest {
    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

    @Test
    public void orderButtonUp() {
        var driver = extension.getDriver();
        var mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.clickAcceptCookie();
        mainPage.clickOrderUp();

        var orderPage = new OrderPage(driver);

        orderPage.fillForWho("Иван", "Иванов", "Зеленоград");
        orderPage.fillOrderField("позвонить за час", orderPage.blackColour, orderPage.twoDays);
        orderPage.checkOrderSuccess();

    }

    @Test
    public void orderButtonDown() {
        var driver = extension.getDriver();
        var mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.clickAcceptCookie();
        mainPage.scrollDownAndClick(mainPage.orderButtonDown);

        var orderPage = new OrderPage(driver);

        orderPage.fillForWho("Пётр", "Петров", "Видное");
        orderPage.fillOrderField("не звонить", orderPage.grayColour, orderPage.threeDays);
        orderPage.checkOrderSuccess();
    }
}
