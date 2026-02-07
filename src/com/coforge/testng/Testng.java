package com.coforge.testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Testng {
	@Test
	public void Chrometest() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		driver.quit();
		
	}
	@Test
	public void EdgeTest() {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://saucelabs.com/");
		driver.manage().window().maximize();
		driver.quit();
		
	}
	@Test
	public void Firefoxtest() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.hollandandbarrett.com/");
		driver.manage().window().maximize();
		driver.quit();
		
	}
		

	
	

}
