package com.radioButtons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Radio_Buttons {

WebDriver driver ;
@Test
public void radiobuttonshow() {

    driver = new ChromeDriver();
	driver.get("https://www.spicejet.com/");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//div[contains(text(),'Students')]")).click();
}
}