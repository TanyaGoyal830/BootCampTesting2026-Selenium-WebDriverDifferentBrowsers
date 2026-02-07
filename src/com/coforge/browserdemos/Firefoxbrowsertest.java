package com.coforge.browserdemos;

import org.openqa.selenium.firefox.FirefoxDriver;

public class Firefoxbrowsertest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.hollandandbarrett.com/");
		driver.manage().window().maximize();
		driver.quit();


	}

}
