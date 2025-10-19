import com.codeborne.selenide.conditions.webdriver.Url;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Objects;
import java.util.Set;

public class FoodMain {


    private static final String Url = "http://localhost:8080/food";
    private final WebDriver webDriver;

    private final By heading = By.className("navbar-brand");

    public FoodMain(WebDriver webDriver) {
        this.webDriver = Objects.requireNonNull(webDriver, "WebDriver must not be null");
    }

    public FoodMain open() {
        try {
            webDriver.get(Url);
            return this;
        } catch (Exception e) {
            throw new RuntimeException("Failed to open URL: " + Url, e);
        }
    }

    public FoodMain getHeadingText() {
        webDriver.findElement(heading).getText();
        return this;
    }

    public FoodMain verifyHeadingText(String expectedText) {
        String actualText = getHeadingText().toString();
        return this;
    }
}
