package praktikum;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class MainPage {
    private final WebDriver driver;

    //принять куки
    By acceptCookie = By.className("App_CookieButton__3cvqF");

    //кнопка заказа вверху
    By orderButtonUp = By.className("Button_Button__ra12g");

    //кнопка заказа внизу
    By orderButtonDown = By.xpath("//div[@class='Home_FinishButton__1_cWm']//*");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openMainPage() {
        driver.get(EnvConfig.BASE_URL);
    }

    public void clickAcceptCookie() {
        driver.findElement(acceptCookie).click();
    }

    public void clickOrderUp() {
        driver.findElement(orderButtonUp).click();
    }

    public void scrollDownAndClick(By button) {
        WebElement clickButton = new WebDriverWait(driver, EnvConfig.EXPLICIT_WAIT)
                .until(ExpectedConditions.presenceOfElementLocated(button));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", clickButton);
        Objects.requireNonNull(new WebDriverWait(driver, EnvConfig.EXPLICIT_WAIT)
                        .until(ExpectedConditions.elementToBeClickable(clickButton)))
                .click();
    }

    public void verifyAnswerMessage(By answer, String expectedText) {
        // проверяем что элемент с текстом отображается
        boolean isHidden = Boolean.parseBoolean(driver.findElement(answer).getAttribute("hidden"));
        assertFalse(isHidden, "Элемент имеет атрибут hidden");
        // проверяем текст в элементе
        String actualText = driver.findElement(answer).getAttribute("innerText");
        assertEquals(actualText, expectedText,
                String.format("Текст не совпадает. Ожидалось: '%s', фактически: '%s'", expectedText, actualText));
    }

}
