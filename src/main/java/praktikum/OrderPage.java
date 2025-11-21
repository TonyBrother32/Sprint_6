package praktikum;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

public class OrderPage {
    private final WebDriver driver;

    //поле ввода имени
    By name = By.xpath("//input[@placeholder='* Имя']");

    //поле ввода фамилии
    By surname = By.xpath("//input[@placeholder='* Фамилия']");

    //поле ввода адреса
    By address = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    //поле метро
    By metro = By.xpath("//input[@tabindex='0']");

    //выбор станции Черкизовская
    By metroStation = By.xpath("//div[normalize-space(text())='Черкизовская']");

    //поле ввода телефона
    By phone = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    //кнопка далее
    By nextButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    //когда привезти самокат
    By whenScooterArriveDate = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    //список срок аренды
    By rentTime = By.xpath("//div[@class='Dropdown-placeholder']");

    //на одни сутки
    By oneDay = By.xpath("//div[contains(concat(' ',@class,' '),'Dropdown') and normalize-space(.)='сутки']");

    //на двое суток
    By twoDays = By.xpath("//div[contains(concat(' ',@class,' '),'Dropdown') and normalize-space(.)='двое суток']");

    //на трое суток
    By threeDays = By.xpath("//div[contains(concat(' ',@class,' '),'Dropdown') and normalize-space(.)='трое суток']");

    //чекбокс цвет самоката черный жемчуг
    By blackColour = By.xpath("//label[@for='black']");

    //чекбокс цвет самоката серая безысходность
    By grayColour = By.xpath("//label[@for='grey']");

    //поле ввода Комментарий для курьера
    By commentForCourier = By.xpath("//input[@placeholder='Комментарий для курьера']");

    //кнопка заказать
    By orderButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    //кнопка подтверждения заказа
    By yesButton = By.xpath("//button[contains(concat(' ',@class,' '),'Button_Button__ra12g') and normalize-space(.)='Да']");

    //Заказ оформлен
    By orderStatus = By.xpath("//div[@class='Order_ModalHeader__3FDaJ']");


    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillForWho(String textName, String textSurname, String textAddress) {
        driver.findElement(name).sendKeys(textName);
        driver.findElement(surname).sendKeys(textSurname);
        driver.findElement(address).sendKeys(textAddress);
        driver.findElement(phone).sendKeys("89102557733");
        driver.findElement(metro).click();
        driver.findElement(metroStation).click();
        driver.findElement(nextButton).click();
    }

    public void fillOrderField(String comment, By colour, By rentDays) {
        driver.findElement(commentForCourier).sendKeys(comment);
        driver.findElement(colour).click();
        driver.findElement(rentTime).click();
        driver.findElement(rentDays).click();
        LocalDate futureDate = LocalDate.now().plusDays(2);
        String formattedDate = futureDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
        driver.findElement(whenScooterArriveDate).sendKeys(formattedDate);
        //WebElement overlay = driver.findElement(whenScooterArriveDate);
        //overlay.click();

    }

    public void checkOrderSuccess() {
        driver.findElement(orderButton).click();
        driver.findElement(yesButton).click();
        String actualText = driver.findElement(orderStatus).getAttribute("innerText");
        assert actualText != null;
        assertTrue(actualText.contains("Заказ оформлен"));
    }
}
