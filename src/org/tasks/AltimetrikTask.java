package org.tasks;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AltimetrikTask extends Baseclass {

	public static void main(String[] args) throws AWTException  {
		
		tolaunchbrowser();
		togiveurl("https://www.google.com/");
		tomax();
		
		WebElement search = driver.findElement(By.id("APjFqb"));
	
		tosendvalue(search, "Altimetrik");
		
		tocliEnter(search);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
}
