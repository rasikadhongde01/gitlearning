package scripts;

import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Alert_Assignment1FeatureScheduleBranch {
	
	WebDriver driver;
	Alert myAlert;
	
  @Test
  //This is modified in feature_schedule branch
  //f is test case method so need to give some meaning full name
  public void loginToSTCTourismWebsite() throws InterruptedException {
	  
	  driver.get("http://www.cookbook.seleniumacademy.com/Alerts.html");
	  driver.findElement(By.xpath("//input[@onclick='showAlert()']")).click();
	  Thread.sleep(3000);
	  myAlert = driver.switchTo().alert();
	  assertEquals(myAlert.getText(), "Hello! I am an alert box!");
	  myAlert.accept();
	  
	  
		
  }
  

  @BeforeClass
  public void beforeClass() {

	  driver = new FirefoxDriver();
  }

  @AfterClass
  public void afterClass() {
	  
	  //driver.quit();
  }

}
