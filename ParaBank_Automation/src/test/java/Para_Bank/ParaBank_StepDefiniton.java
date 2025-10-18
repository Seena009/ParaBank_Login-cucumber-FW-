package Para_Bank;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ParaBank_StepDefiniton {
	
	   public static WebDriver driver;
	   public static WebDriverWait wait ; 
	   

@Given("User launches Chrome browser and enter valid url")
public void user_launches_chrome_browser() {
       ChromeOptions ch = new ChromeOptions();
        ch.addArguments("--guest");
        driver = new ChromeDriver(ch);
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
   wait = new WebDriverWait(driver, Duration.ofSeconds(10));    
}

@Given("User opens the ParaBank registration page")
public void user_opens_the_para_bank_registration_page() {
       driver.findElement(By.xpath("//a[text()='Register']")).click();
}

@When("User enters valid {string}, {string}, {string}, {string}, {string}, {string}, {string}, and {string}")
public void user_enters_valid_and(String y, String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
    driver.findElement(By.id("customer.firstName")).sendKeys(y);
    driver.findElement(By.id("customer.lastName")).sendKeys(string2);
    driver.findElement(By.id("customer.address.street")).sendKeys(string3);
    driver.findElement(By.id("customer.address.city")).sendKeys(string4);
    driver.findElement(By.id("customer.address.state")).sendKeys(string5);
    driver.findElement(By.id("customer.address.zipCode")).sendKeys(string6);
    driver.findElement(By.id("customer.phoneNumber")).sendKeys(string7);
    driver.findElement(By.id("customer.ssn")).sendKeys(string8);
}

@When("User enters {string}, {string}, and {string}")
public void user_enters_and(String string1, String string2, String string3) {
   driver.findElement(By.id("customer.username")).sendKeys(string1);
   driver.findElement(By.id("customer.password")).sendKeys(string2);
   driver.findElement(By.id("repeatedPassword")).sendKeys(string3);
}

@Then("User clicks on Register button")
public void user_clicks_on_register_button() {
  driver.findElement(By.xpath("//input[@value='Register']")).click();
}

@Then("User should see the registration confirmation message")
public void user_should_see_the_registration_confirmation_message() {
	
WebElement aa =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='title']")));
	String a = aa.getText();
	System.out.println(a);
	
	
	
}

 @Given("User enter browser and enter valid url")
 public void browser()
 {
	  ChromeOptions ch = new ChromeOptions();
      ch.addArguments("--guest");
      driver = new ChromeDriver(ch);
      driver.get("https://parabank.parasoft.com/parabank/register.htm");
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 }
  
 @Then("user enter valid {string} and {string}")
  public void username_password (String un, String pas)
  {
	 driver.findElement(By.name("username")).sendKeys(un);
	 driver.findElement(By.name("password")).sendKeys(pas);
	 
  }
 
 @Then("user clicks on login button")
 public void login_button()
 {
	 driver.findElement(By.xpath("//input[@value='Log In']")).click();
 }
 
 @Then("user enter homepage")
 public void homepage()
 {
	try {
		
   WebElement homepage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='smallText']")));
    if(homepage.isDisplayed())
    {
    	System.out.println(homepage.getText() + "   Login Successfull");
    }
	} catch (Exception e) {
		
	} 
	  
	try {
		
	WebElement Error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='error']")));
	   if(Error.isDisplayed())
	    {
	    	System.out.println(Error.getText() + "   Login Failed");
	    }

	} catch (Exception e) {
		
	}

 }

 @Then("User closes the browser")
 public void closes() throws Exception
 {
	 Thread.sleep(Duration.ofSeconds(05));
	  driver.quit();
	  
 }

	
}
