import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;

public class Ioncudos {

    public static void main(String[] args) throws Exception {

        String username = "YOUR_EMAIL";
        String password = "YOUR_PASSWORD";
        String expectedTitle = "IONERP";

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://vvce.ion-education.in/login");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")))
                .sendKeys(username);

            driver.findElement(By.id("password")).sendKeys(password);

            driver.findElement(By.xpath("//button[@type='submit' and normalize-space()='Sign In']")).click();

            Thread.sleep(3000);

            String actual = driver.getTitle();
            boolean pass = expectedTitle.equals(actual);

            System.out.println("RESULT: " + (pass ? "PASS" : "FAIL")
                    + " (Actual Title: " + actual + ")");

            if (!pass) {
                throw new AssertionError("Login verification failed!");
            }

        } finally {
            driver.quit();
        }
    }
}
