package com;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demo 
{
	WebDriver driver;
	static Logger log = Logger.getLogger(Demo.class.getName());
	Properties pro = new Properties();
	
@BeforeSuite
public void OpenBrowser()
{
	System.setProperty("webDriver.chrome.driver", "D:\\Downloads_Copy\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	driver = new ChromeDriver();
	log.info("Browser Open");
}
@BeforeTest
public void EnterURL() throws IOException
{
	driver.get("https://www.amazon.in/");
	log.info("Amazon Website");
	
	FileInputStream fis = new FileInputStream("D:\\Downloads_Copy\\Assingnment1.properties");
	pro.load(fis);
	
}
@BeforeClass
public void Maximize()
{
	driver.manage().window().maximize();
}
@BeforeMethod
public void DbConnection()
{
	log.info("DbConnection");
}
@Test
public void LoginCheck()
{
	log.info("Amazon ");
}
@Test
public void URLCheck()
{
	log.info("Amazon ");
}

@AfterMethod
public void AllScreenshot() throws IOException
{
	log.info("All screenshot captured Please check folder");
	File file = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileUtils.copyFileToDirectory(file, new File("D:\\AssignmentScreenshots"));
	
}
@AfterClass
public void DbConnectionClose()
{
	log.info("DataBase Connection Close");
}
@AfterTest
public void DeleteCookies()
{
	log.info("");
}
@AfterSuite
public void DriverClose()
{
	
}
}}