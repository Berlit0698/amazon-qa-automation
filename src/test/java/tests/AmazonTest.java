package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.*;
import pages.HomePage;
import pages.ResultsPage;

import java.time.Duration;

public class AmazonTest {

    WebDriver driver;
    HomePage homePage;
    ResultsPage resultsPage;

    @BeforeClass
    public void setup(){

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.com");

        // ✅ AGREGAR ESTO ↓↓↓
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.titleContains("Amazon"));

        // OPCIONAL (si Amazon redirecciona)
        // Thread.sleep(3000);

        homePage = new HomePage(driver);
        resultsPage = new ResultsPage(driver);
    }

    @Test
    public void amazonChallengeTest(){

        homePage.searchProduct("zapatos");

        resultsPage.filterByBrand("Skechers");
        resultsPage.filterPrice("100","200");

        resultsPage.printResultsCount();

        resultsPage.sortBy("price-desc-rank");
        resultsPage.printTop5Products();

        resultsPage.sortBy("date-desc-rank");
        resultsPage.printTop5Products();

        resultsPage.sortBy("review-rank");
        resultsPage.printTop5Products();
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}
