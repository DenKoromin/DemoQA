package DZ;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.junit.jupiter.api.Assertions;

public class RegistrationsFromTest extends BaseTest {

    @Test
    public void fillAllFieldsTest() {

        driver.get("https://demoqa.com/automation-practice-form");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userForm")));

        driver.findElement(By.id("firstName")).sendKeys("Denis");
        driver.findElement(By.id("lastName")).sendKeys("Kotomin");
        driver.findElement(By.id("userEmail")).sendKeys("DenKot@mail.ru");

        driver.findElement(By.xpath("//label[text()='Male']")).click();

        driver.findElement(By.id("userNumber")).sendKeys("8960475745");

        driver.findElement(By.id("dateOfBirthInput")).click();

        driver.findElement(By.className("react-datepicker__month-select"))
                .sendKeys("May");

        driver.findElement(By.className("react-datepicker__year-select"))
                .sendKeys("1995");

        driver.findElement(By.xpath("//div[text()='15']")).click();

        driver.findElement(By.id("subjectsInput"))
                .sendKeys("English");
        driver.findElement(By.xpath("//div[contains(text(),'English')]"))
                .click();

        WebElement sports = driver.findElement(
                By.xpath("//label[text()='Sports']")
        );

// JS  (ОДИН РАЗ)
        JavascriptExecutor js = (JavascriptExecutor) driver;


        js.executeScript("arguments[0].click();", sports);


        driver.findElement(By.id("uploadPicture"))
                .sendKeys("/Users/deniskotomin/Downloads/IMG_4036.HEIC");


        driver.findElement(By.id("currentAddress"))
                .sendKeys("Череповец ул. Рыбинская 55");


        js.executeScript("window.scrollBy(0,500)");

        WebElement state = driver.findElement(By.id("state"));
        driver.findElement(By.id("state")).click();
        driver.findElement(By.xpath("//div[text()='NCR']")).click();

        WebElement city = driver.findElement(By.id("city"));
        driver.findElement(By.id("city")).click();
        driver.findElement(By.xpath("//div[text()='Delhi']")).click();

        driver.findElement(By.id("submit")).click();


    }


    @Test
    public void fillRequiredFieldsOnlyTest() {

        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName")).sendKeys("Denis");
        driver.findElement(By.id("lastName")).sendKeys("Kotomin");

        driver.findElement(By.xpath("//label[text()='Male']")).click();

        driver.findElement(By.id("userNumber"))
                .sendKeys("8960475745");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");

        driver.findElement(By.id("submit")).click();

        String modalTitle =
                driver.findElement(By.id("example-modal-sizes-title-lg"))
                        .getText();

        Assertions.assertEquals(
                "Thanks for submitting the form",
                modalTitle
        );
    }


    @Test
    public void emptyFirstNameTest() {

        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("lastName"))
                .sendKeys("Petrov");

        driver.findElement(By.xpath("//label[text()='Male']")).click();

        driver.findElement(By.id("userNumber"))
                .sendKeys("8960475745");
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");
        driver.findElement(By.id("submit")).click();


        // проверим, что модельное окно не открывается
        Assertions.assertTrue(
                driver.findElements(
                        By.id("example-modal-sizes-title-lg")
                ).isEmpty()
        );
    }

    @Test
    public void emptyLastNameTest() {

        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName"))
                .sendKeys("Denis");

        driver.findElement(By.xpath("//label[text()='Male']")).click();

        driver.findElement(By.id("userNumber"))
                .sendKeys("8960475745");
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");

        driver.findElement(By.id("submit")).click();

        // проверим, что модельное окно не открывается
        Assertions.assertTrue(
                driver.findElements(
                        By.id("example-modal-sizes-title-lg")
                ).isEmpty());
    }

    @Test
    public void invalidEmailTest() {

        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName"))
                .sendKeys("Denis");

        driver.findElement(By.id("lastName"))
                .sendKeys("Kotomin");

        driver.findElement(By.id("userEmail"))
                .sendKeys("wrongEmail");

        driver.findElement(By.xpath("//label[text()='Male']")).click();

        driver.findElement(By.id("userNumber"))
                .sendKeys("8960475453");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");

        driver.findElement(By.id("submit")).click();

        String className =
                driver.findElement(By.id("userEmail"))
                        .getAttribute("class");

        Assertions.assertTrue(className.contains("field-error"));
    }
}



