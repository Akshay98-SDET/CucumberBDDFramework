package stepDefinition;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchstepDefn {

    WebDriver driver;

    @Given("user is on home page")
    public void user_is_on_home_page() {
      driver = new ChromeDriver();
      driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
    }
    @When("user search for product {string}")
    public void user_search_for_product(String string) {
        driver.findElement(By.cssSelector("input[type=\"search\"]")).sendKeys("Tom");
    }
    @When("extract the actual name of the product")
    public void extract_the_actual_name_of_the_product() {
        String ActualProduct = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div/h4")).getText();
        System.out.println(ActualProduct);
    }
    @Then("search for same product on offer page and check if product exist")
    public void search_for_same_product_on_offer_page_and_check_if_product_exist() {
        driver.findElement(By.linkText("Top Deals")).click();
    }
}
