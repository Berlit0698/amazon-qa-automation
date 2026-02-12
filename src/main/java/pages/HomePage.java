package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class HomePage extends BasePage {

    By searchBox = By.id("twotabsearchtextbox");

    public HomePage(WebDriver driver){
        super(driver);
    }

    public void searchProduct(String product){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement search =
                wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

        search.clear();
        search.sendKeys(product);
        search.submit();
    }
}
