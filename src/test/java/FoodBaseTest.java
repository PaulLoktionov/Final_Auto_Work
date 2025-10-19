import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FoodBaseTest {

    protected WebDriver webDriver;

    protected FoodMain foodMain;

    @BeforeEach
    public void setUp() {
        webDriver = new ChromeDriver();
        foodMain = new FoodMain(webDriver);
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }

    @AfterEach
    public void tearDown() {
        webDriver.close();
    }
}
