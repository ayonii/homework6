package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PracticeFormPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы
    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By emailField = By.id("userEmail");
    private By genderMaleLabel = By.cssSelector("label[for='gender-radio-1']");
    private By mobileField = By.id("userNumber");
    private By submitButton = By.id("submit");

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openPage() {
        driver.get("https://demoqa.com/automation-practice-form");
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
    }

    public void setFirstName(String value) {
        driver.findElement(firstNameField).sendKeys(value);
    }

    public void setLastName(String value) {
        driver.findElement(lastNameField).sendKeys(value);
    }

    public void setEmail(String value) {
        driver.findElement(emailField).sendKeys(value);
    }

    public void setGender() {
        WebElement label = driver.findElement(genderMaleLabel);
        // Прокручиваем до элемента, чтобы избежать перекрытия
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoViewIfNeeded(true);", label);
        label.click();
    }

    public void setMobile(String value) {
        driver.findElement(mobileField).sendKeys(value);
    }

    public void submitForm() {
        WebElement submitButton = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", submitButton);
        submitButton.click();
    }

    public Map<String, String> getSubmissionResults() {
        Map<String, String> results = new HashMap<>();

        // Ждём появления модального окна
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-content")));

        // Парсим таблицу результатов
        List<WebElement> rows = modal.findElements(By.cssSelector(".table tbody tr"));
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() == 2) {
                String label = cells.get(0).getText().trim();
                String value = cells.get(1).getText().trim();
                results.put(label, value);
            }
        }

        return results;
    }
}