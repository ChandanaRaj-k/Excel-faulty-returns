package Genericlibrary;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;


public class base_class {
	public static WebDriver driver;//driver=variable
	public static Logger logger;
	
	@BeforeTest
	public void LaunchBrowser()
	{
		logger =Logger.getLogger("faultycreate automation framework");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		//Dimension dimension = new Dimension(1200, 1200);//to give fixed length of browser. 
        //driver.manage().window().setSize(dimension);
		driver.get("http://192.168.6.64:501/");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		logger.info("url entered"); 
	}
}
