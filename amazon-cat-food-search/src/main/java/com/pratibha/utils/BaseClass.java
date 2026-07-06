package com.pratibha.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {


	
	public static WebDriver driver;
	
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/s?k=cat+food+dry&crid=VTN48MSRJPZR&sprefix=cat%2Caps%2C331&ref=nb_sb_ss_mvt-t11-ranker_ci_hl-bn-left_1_3");
	}
	
}
