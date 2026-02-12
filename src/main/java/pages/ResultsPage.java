package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class ResultsPage extends BasePage {

    WebDriverWait wait;

    public ResultsPage(WebDriver driver){
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    // =========================
    // FILTRO MARCA
    // =========================
    public void filterByBrand(String brand){

        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("[data-component-type='s-search-result']")
            ));

            scrollDown(800);

            WebElement brandElement = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(text(),'"+brand+"')]")
                    )
            );

            brandElement.click();

        }catch(Exception e){
            System.out.println("Filtro marca no aplicado: " + brand);
        }
    }

    // =========================
    // FILTRO PRECIO (ULTRA ROBUSTO)
    // =========================
    public void filterPrice(String min, String max){

        try{

            scrollDown(1500);
            Thread.sleep(2000);

            List<WebElement> minInputs = driver.findElements(By.cssSelector("input[id*='low'], input[name*='low']"));
            List<WebElement> maxInputs = driver.findElements(By.cssSelector("input[id*='high'], input[name*='high']"));

            if(minInputs.size() == 0 || maxInputs.size() == 0){
                System.out.println("Filtro precio no disponible en esta búsqueda");
                return;
            }

            WebElement lowPrice = minInputs.get(0);
            WebElement highPrice = maxInputs.get(0);

            lowPrice.clear();
            lowPrice.sendKeys(min);

            highPrice.clear();
            highPrice.sendKeys(max);

            driver.findElement(By.cssSelector("input.a-button-input")).click();

            Thread.sleep(3000);

            System.out.println("Filtro precio aplicado");

        }catch(Exception e){
            System.out.println("Filtro precio no aplicado");
        }
    }



    // =========================
    // LOCATOR FALLBACKS
    // =========================
    private WebElement findPriceInputLow(){

        List<By> locators = List.of(
                By.id("low-price"),
                By.name("low-price"),
                By.xpath("//input[contains(@placeholder,'Min')]")
        );

        return findElementWithFallback(locators);
    }

    private WebElement findPriceInputHigh(){

        List<By> locators = List.of(
                By.id("high-price"),
                By.name("high-price"),
                By.xpath("//input[contains(@placeholder,'Max')]")
        );

        return findElementWithFallback(locators);
    }

    private void clickApplyPrice(){

        List<By> locators = List.of(
                By.cssSelector("input.a-button-input"),
                By.xpath("//input[@type='submit']")
        );

        WebElement btn = findElementWithFallback(locators);
        btn.click();
    }

    private WebElement findElementWithFallback(List<By> locators){

        for(By locator : locators){
            try{
                return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            }catch(Exception ignored){}
        }

        throw new RuntimeException("Elemento no encontrado con ningún locator fallback");
    }

    // =========================
    // SORT
    // =========================
    public void sortBy(String sortValue){

        try{
            WebElement sortDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("s-result-sort-select")
                    )
            );

            new Select(sortDropdown).selectByValue(sortValue);

        }catch(Exception e){
            System.out.println("Sort no aplicado: " + sortValue);
        }
    }

    // =========================
    // PRINT RESULT COUNT
    // =========================
    public void printResultsCount(){

        List<WebElement> results = driver.findElements(
                By.cssSelector("[data-component-type='s-search-result']")
        );

        System.out.println("Total resultados: " + results.size());
    }

    // =========================
    // PRINT TOP 5
    // =========================
    public void printTop5Products(){

        try{

            Thread.sleep(2000);

            List<WebElement> results = driver.findElements(By.cssSelector("div[data-asin]"));

            if(results.size() == 0){
                results = driver.findElements(By.cssSelector("[data-component-type='s-search-result']"));
            }

            System.out.println("Total resultados: " + results.size());
            System.out.println("===== TOP 5 =====");

            int printed = 0;

            for(WebElement product : results){

                try{

                    String title = product.findElement(By.cssSelector("h2 span")).getText();

                    if(!title.isEmpty()){
                        printed++;
                        System.out.println(printed + " - " + title);
                    }

                    if(printed == 5) break;

                }catch(Exception ignored){}
            }

        }catch(Exception e){
            System.out.println("No se pudieron obtener resultados");
        }
    }



    // =========================
    // UTIL
    // =========================
    private void scrollDown(int pixels){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,"+pixels+")");
    }
}
