package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
//Modifying the file to see what it shows in git status and this for learning purpose
public class MyFirstSeleniumTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		driver.get("https://nichethyself.com/tourism/home.html");
		driver.manage().window().maximize();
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
		
		if (expectedTitle.equals(actualTitle)) {
			System.out.println("Test pass");
		}
		else {
			System.out.println("Test fail");
			
		}
		
		driver.quit();
		

	}

}
