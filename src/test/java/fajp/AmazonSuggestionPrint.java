package fajp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class AmazonSuggestionPrint {

    public static void main(String[] args) {
        String url = "https://www.amazon.in/";
        WebDriver driver = new ChromeDriver();
        driver.get(url);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 16");
        List<WebElement> suggestionList = driver.findElements(By.cssSelector(".s-suggestion.s-suggestion-ellipsis-direction"));
        for (WebElement suggestion : suggestionList) {
            System.out.println(suggestion.getText());
        }
        driver.quit();
    }
}
