package com.rvz.app;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	//Amazon Test
    	try {
    	WebDriver webDriver=new ChromeDriver();
    	webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	webDriver.get("https://www.google.in/");
    	
    	WebElement text_Box=webDriver.findElement(By.name("q"));
    	
    	text_Box.sendKeys("www.youtube.com");
    	
			webDriver.findElement(By.name("btnK")).click();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

    	
    	System.out.println("working..");
    }
}
