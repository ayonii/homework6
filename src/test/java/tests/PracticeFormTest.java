package tests;

import pages.PracticeFormPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.assertj.core.api.Assertions;
import com.github.javafaker.Faker;

import java.util.Map;

public class PracticeFormTest {

    private static WebDriver driver;
    private static PracticeFormPage formPage;
    private static Faker faker;

    @BeforeAll
    static void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--headless=new"); // headless-режим
        options.addArguments("--window-size=1920,1080"); // важно для headless

        driver = new ChromeDriver(options);
        formPage = new PracticeFormPage(driver);
        faker = new Faker();
    }

    @BeforeEach
    void beforeEach() {
        formPage.openPage();
    }

    @Test
    @DisplayName("Позитивный сценарий: заполнение формы и проверка результатов")
    void positiveScenario() {
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = faker.internet().emailAddress();
        String mobile = faker.number().digits(10); // обязательно 10 цифр

        formPage.setFirstName(firstName);
        formPage.setLastName(lastName);
        formPage.setEmail(email);
        formPage.setGender();
        formPage.setMobile(mobile);
        formPage.submitForm();

        Map<String, String> results = formPage.getSubmissionResults();

        Assertions.assertThat(results.get("Student Name"))
                .isEqualTo(firstName + " " + lastName);
        Assertions.assertThat(results.get("Student Email"))
                .isEqualTo(email);
        Assertions.assertThat(results.get("Mobile"))
                .isEqualTo(mobile);
    }

    @Test
    @DisplayName("Негативный сценарий: пустое имя")
    void negativeScenarioEmptyFirstName() {
        // Заполняем всё, кроме имени
        formPage.setLastName(faker.name().lastName());
        formPage.setEmail(faker.internet().emailAddress());
        formPage.setGender();
        formPage.setMobile(faker.number().digits(10));
        formPage.submitForm();

        // Проверяем, что модальное окно НЕ появилось
        Assertions.assertThatThrownBy(() ->
                driver.findElement(By.className("modal-content"))
        ).isInstanceOf(NoSuchElementException.class);
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}