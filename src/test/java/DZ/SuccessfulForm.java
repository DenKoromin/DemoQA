package DZ;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.junit.jupiter.api.Assertions;
public class SuccessfulForm extends BaseTest {
    @Test
    public void successfulTextBoxTest() {

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName"))
                .sendKeys("Denis");

        driver.findElement(By.id("userEmail"))
                .sendKeys("Denkot@mail.ru");

        driver.findElement(By.id("currentAddress"))
                .sendKeys("London");

        driver.findElement(By.id("permanentAddress"))
                .sendKeys("Moskow");

        driver.findElement(By.id("submit")).click();

        String result = driver.findElement(
                By.className("border")
        ).getText();

        Assertions.assertTrue(result.contains("Denis"));
        Assertions.assertTrue(result.contains("DenKot@mail.ru"));
        Assertions.assertTrue(result.contains("London"));
        Assertions.assertTrue(result.contains("Moskow"));
    }

    @Test
    public void invalidEmailTextBoxTest() {

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName"))
                .sendKeys("Denis");

        driver.findElement(By.id("userEmail"))
                .sendKeys("wrongEmail");

        driver.findElement(By.id("submit")).click();

        String className =
                driver.findElement(By.id("userEmail"))
                        .getAttribute("class");

        Assertions.assertTrue(className.contains("field-error"));
    }
}



