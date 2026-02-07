package com.coforge.browserdemos;

import org.openqa.selenium.chrome.ChromeDriver;

public class Chromebrowsertest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		driver.quit();

	}

}
