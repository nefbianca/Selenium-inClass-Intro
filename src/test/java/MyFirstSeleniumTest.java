import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyFirstSeleniumTest {

   // public final String stringForSearch = "Google EU User Consent policy";

    public static void main(String[] args){

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.cookieyes.com/blog/analytics-without-cookie-banner/");

        WebElement blogButton = driver.findElement(By.cssSelector("span.logo-text"));
        blogButton.click();

        WebElement searchBar = driver.findElement(By.xpath("//input[@type='search']"));
        searchBar.sendKeys("Google EU User Consent policy");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By searchElementLocator = By.xpath("//div[@class='is-title']/a'");
        WebElement searchElement = wait.until(ExpectedConditions.elementToBeClickable(searchElementLocator));
        searchElement.click();

        driver.close();
    }
}
