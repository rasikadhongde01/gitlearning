package scripts;

import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
//Made this change from Main branch
public class Dropdown_Assignment {
	
	WebDriver driver;
  @Test

//Modifying the file in Main branch to see how one file will be used in 2 branches
  //Added comment after staging
  //Added comment to check git diff command
  //f is test case method so need to give some meaning full name
  public void loginToSTCTourismWebsite() throws InterruptedException {
	  
	  driver.get("https://demoqa.com/automation-practice-form");
	  
	  WebElement citychb = driver.findElement(By.id("city"));
	  
	  if(citychb.isEnabled())
	  {
		  System.out.println("Checkbox is Disabled");
	  }
	  else
	  {
		  System.out.println("Checkbox is enabled");
	  }
	  
	  WebElement firstName = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
	  firstName.sendKeys("Rasika");
	  
	  WebElement lastName = driver.findElement(By.id("lastName"));
	  lastName.sendKeys("Kulkarni");
	  
	  String enteredName = firstName.getAttribute("value");
	  String enteredLastName = lastName.getAttribute("value");
	  
	  System.out.println("First Name= " + enteredName);
	  System.out.println("Last Name= " + enteredLastName);
	  
		
	  WebElement email = driver.findElement(By.xpath("//input[@placeholder='name@example.com']"));
	  email.sendKeys("xyz@com");
	  
	  String enteredEmail = email.getAttribute("value");
	  System.out.println("Email ID is= " + enteredEmail);
	  
	  //driver.findElement(By.xpath("//div[@id='genterWrapper']/div[2]/div[2]/label")).click();
	  
	  WebElement mobNum = driver.findElement(By.xpath("//input[@placeholder='Mobile Number']"));
	  mobNum.sendKeys("1234567891");
	  
	  WebElement dob = driver.findElement(By.xpath("//input[@value='13 Sep 2024']"));
	  dob.clear();
	  //dob.sendKeys("21 Sep 2020");
	  
	  //Thread.sleep(5000);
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
