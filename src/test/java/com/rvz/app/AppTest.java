package com.rvz.app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Unit test for simple App.
 */
public class AppTest {

	private WebDriver webDriver;

	@BeforeEach
	public void setUpDriver() {
		webDriver = new ChromeDriver();
	}

	@Test
	public void testOpenGoogle() {
		webDriver.get("http://localhost:5173/");
		String s1 = webDriver.getCurrentUrl();
		assertEquals("http://localhost:5173/", s1);
	}

	@Test
	public void testOpenGoogleSearch() {
//		webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		webDriver.get("http://localhost:5173/");

		WebElement text_Box = webDriver.findElement(By.id("base"));

		
		List<WebElement> list=webDriver.findElements(By.cssSelector("container"));
		System.out.println(list);
	}

	@AfterEach
	public void takeDownDriver() {
		webDriver.close();
	}
}
