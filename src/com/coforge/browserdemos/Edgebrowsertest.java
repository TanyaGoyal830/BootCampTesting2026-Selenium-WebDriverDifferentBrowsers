package com.coforge.browserdemos;

import org.openqa.selenium.edge.EdgeDriver;

public class Edgebrowsertest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://saucelabs.com/");
		driver.manage().window().maximize();
		driver.quit();


	}

}
