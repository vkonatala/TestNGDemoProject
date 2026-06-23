package com.demo;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoTest {
	
	WebDriver driver=null;
	
	@BeforeMethod
	public void launchDriver() {
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().window().fullscreen();
		
	}

	@Test
	public void testOne()
	{
		driver.get("https://testautomationpractice.blogspot.com");
		System.out.print(driver.getTitle());
	}
	
	@AfterMethod
	public void quitBrowser() {
	
		if(driver !=null) {
			driver.quit();
		}
	}
	
}
