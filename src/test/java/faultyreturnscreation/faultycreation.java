package faultyreturnscreation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Genericlibrary.base_class;
import POM.faultycreate;
import Re_usable_classes.ExcelHandling;


public class faultycreation extends base_class
{
	@DataProvider
	public Object[][] getTestdata() throws IOException
	{
		return ExcelHandling.getExcelData("Sheet1");
	}
	@Test(dataProvider = "getTestdata")
	 public void returnc(
			   String Username,
			   String pwd,
			   String Returntype,
			   String Manualnumber, 
			   String frdate,
			   String TCcode, 
			   String TCsl,
			   String ManufacturerDate, 
			   String Manufacturer, 
			   String Capacity,
			   String TCName,
			   String DateOfWarranty,			   
			   String WarrantyTimeline,
			   String warrantyTime
			   ) throws Exception
	 {
			faultycreate fr = new faultycreate(driver);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		fr.setlogin(Username);
		
		fr.setpwd(pwd);
		
		fr.clickcaptcha();
		
		fr.clicksignin();
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total number of links: " + links.size());
		
		fr.clicktrans();
		
		fr.clickfaulty();
		
		fr.newbutton();
		
		fr.selectReturnType(Returntype);
		
		fr.enterManualNumber(Manualnumber);
		
		fr.selectDate(frdate);
		
//	    fr.itemCode("10201007");
//	    
//	    fr.clickaddbtn();
		
		String[] itemsArr = {"10201003"};//, "10201006","10201003"
		
		List<String> items = new ArrayList<>(Arrays.asList(itemsArr));
		
	    fr.addItems(items);
	    
	   Map<String, String> stockQuantitiesWithItemCodes = fr.getStockQuantitiesWithItemCodes();
	   
	   System.out.println(stockQuantitiesWithItemCodes);
	   
	   List<WebElement> quantitiesLinks = fr.getQuantitiesLink();
	   
	   for(int i=0; i<quantitiesLinks.size(); i++) {
		   try{
			   quantitiesLinks.get(i).click();
		   }catch(StaleElementReferenceException ex)
		   {
			   System.out.println(ex);
		   }
		   
		   fr.addTcButton();
		   
		   fr.tcCodeNo(TCcode);
		   
		   fr.tcSlNo(TCsl);
		   
		   js.executeScript("arguments[0].value='Sendkeys';", "24-Oct-2024");
		   
		   fr.TcmanufactureDate(ManufacturerDate);
		   
		   fr.manufacturerDropdown(Manufacturer);
		   
		   fr.capacityDropdown(Capacity);
		   
		   //js.executeScript("arguments[0].value='Sendkeys';", "24-Oct-2024");
		   
		   fr.tcName(TCName);
		   
		   fr.warrantyDate(DateOfWarranty);
		   
		   //fr.warrantyTimeLine("YEARS");
		   
		   fr.warrantyTime(WarrantyTimeline);
		   
		   fr.warrantyTimeAddbtn();
		   
		   fr.tcDetailsAddBtn();
		   
      	 //  fr.tcSaveBtn();
	   }
	    
	}}

