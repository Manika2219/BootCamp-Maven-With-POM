package com.CoforgeTestAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MavenTestWithPOM {
	WebDriver driver;
	String ChromeBaseUrL = "https://www.netflix.com/in/";
	String FireFoxBaseUrl = "https://www.hbo.com/";
	String EdgeBaseUrl = "https://www.primevideo.com/offers/nonprimehomepage/ref=dv_web_force_root";
	
	@Test(priority = 2)
	public void ChromeTest() {
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompleteProgram\\IntegrationMavenProjectwithPOM\\Chrome Browser Jars\\chromedriver.exe");
		 driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get(ChromeBaseUrL);
	    
	     String expectedTitle = "Downloads | Selenium";
	     String actualTitle = driver.getTitle();
	    
	     String url =driver.getCurrentUrl();
	    
	     int urlLength = url.length();
	     System.out.println("Current Url:"+ url);
	     System.out.println("URL Length:"+urlLength);
	    
	     if(actualTitle.equals(expectedTitle)) {
	    	 System.out.println("Title matched: Test Script Passed: Did a wonderful job.....!");
	     }
	     else {
	    	 System.out.println("Title not matched : Test Script Failed ");
	     }
	     String actualUrl = url;
	     String expectedUrl =driver.getCurrentUrl();
	     driver.navigate().refresh();
	     if(actualUrl.equals(expectedUrl)) {
	    	 System.out.println("URL matched: test Script passed: did a wonderful job....!");
	     }
	     else
	    	 System.out.println("Url Not matched : test Script Failed");
	     driver.quit();
	}
	@Test (priority=1)
	public void FirefoxTest() {
		System.setProperty("webdriver.gecko,driver", "C:\\SeleniumCompleteProgram\\BootCampMavenIntegrationWithJenkinsDemo\\Firefox Driver Jars\\geckodriver.exe");
		 driver = new FirefoxDriver();
		 driver.manage().window().maximize();
	     driver.get(FireFoxBaseUrl);
	}
	@Test (priority =2)
	public void EdgeTest() {
		System.setProperty("webdriver.edge.driver", "C:\\SeleniumCompleteProgram\\BootCampMavenIntegrationWithJenkinsDemo\\Edge Driver Jars\\msedgedriver.exe");
		driver = new EdgeDriver();
		driver.manage().window().maximize();
	     driver.get(EdgeBaseUrl);
	}
	
}
