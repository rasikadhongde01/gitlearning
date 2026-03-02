package scripts;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;

public class MyFirstTestNGTest {
	
	WebDriver driver;
	
  @Test
  public void loginToSTCTourism() throws InterruptedException {
	  
	  driver.get("https://nichethyself.com/tourism/home.html");
	  WebElement user = driver.findElement(By.name("username"));
		user.sendKeys("stc123");
		
		//WebElement password = driver.findElement(By.name("password"));
		//password.sendKeys("12345");
		
		driver.findElement(By.name("password")).sendKeys("12345");
		user.submit();
		
		Thread.sleep(3000);
		
		/* driver.findElement(By.name("password")).submit();-- we can write like as we have not declared the varible */
		
		String expectedTitle = "My account";
		String actualTitle = driver.getTitle();
		
		System.out.println("Expected Title:" + expectedTitle);
		System.out.println("Actual Title:" + actualTitle);
		
		/*if (expectedTitle.equals(actualTitle)) {
			System.out.println("Test pass");
		}
		else {
			System.out.println("Test fail");
			
		}*/
		assertEquals(actualTitle, expectedTitle);
  }
  
  @Test
  public void googleSearch() {
	  
	  driver.get("https://www.google.com/");
	  driver.findElement(By.name("q")).sendKeys("Selenium");
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  
		
  }

  @AfterMethod
  public void afterMethod() {
	  
  }

  @BeforeClass
  public void beforeClass() {
	  driver = new FirefoxDriver();
		driver.manage().window().maximize();
  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}
