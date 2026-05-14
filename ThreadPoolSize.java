package learningTestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadPoolSize {
	
	@Test(invocationCount = 5, threadPoolSize = 5) 
	public void loginTest() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("mani250608@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Mani@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();

		Reporter.log("User Logged Successfully......");
		Thread.sleep(2000);
		driver.quit();
		
	}
}
