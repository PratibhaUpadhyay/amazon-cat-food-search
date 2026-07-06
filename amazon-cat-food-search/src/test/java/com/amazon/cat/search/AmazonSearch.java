package com.amazon.cat.search;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearch {

	WebDriver driver;
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/s?k=cat+food+dry&crid=VTN48MSRJPZR&sprefix=cat%2Caps%2C331&ref=nb_sb_ss_mvt-t11-ranker_ci_hl-bn-left_1_3");
	
	
	//Select CheckBoxes ;
		
	
	
	}
	
	
	

}
