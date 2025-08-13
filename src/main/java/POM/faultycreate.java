package POM;

import java.time.Duration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
//import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import Genericlibrary.base_class;

public class faultycreate extends base_class 
{
	public faultycreate(WebDriver driver) 
{
		PageFactory.initElements(driver, this); //this =current class objects to bind webdriver instance.
	
} 
	@FindBy(xpath="//input[@id=\"txtLoginName\"]") //css="input#txtLoginName" xpath using css 
	private WebElement login_txt; 
	public void setlogin(String username) // no return type. 
	{
		login_txt.sendKeys(username);
	}
	
	@FindBy(xpath="//input[@id=\"txtpassword\"]")
	private WebElement login_pwd;
	public void setpwd(String pwd)
	{
		login_pwd.sendKeys(pwd);
	}
	
	@FindBy(xpath="//input[@id='cpatchaTextBox']")
	public WebElement login_captcha;
	public void clickcaptcha() throws InterruptedException
	{
		login_captcha.click();
		Thread.sleep(4000);
	}
	
	@FindBy(xpath="//button[contains(.,'Sign in')]")
	private WebElement signin_btn;
	public void clicksignin()
	{
		signin_btn.click();
	}
	
	@FindBy(xpath="//span[contains(.,'Transaction')]")
	private WebElement Transaction_btn;
	public void clicktrans()
	{
		Transaction_btn.click();
	}
	
	@FindBy(xpath="//span[contains(.,'Faulty Return')]")
	private WebElement faultyform_btn;
	public void clickfaulty()
	{
		faultyform_btn.click();
	}
	
	@FindBy(xpath="//input[@onclick='return NewClick()']")
	private WebElement clicknew_btn;
	public void newbutton()
	{
		clicknew_btn.click();
	}
	
	@FindBy(css="select#ddlCategory") //when there is a tag name as "select" we need follow the steps as written in this xpath. 
	private WebElement returntype_dropdown;
	public void selectReturnType(String returnType)
	{
		Select se=new Select(returntype_dropdown);
		se.selectByVisibleText(returnType);
	}
	
    @FindBy(xpath="//input[@id=\"txtManualNo\"]")
    private WebElement manualtext;
    public void enterManualNumber(String manualnumber)
    {
    	manualtext.sendKeys(manualnumber);
    }
    
	@FindBy(css="input#txtFrDate")
	private WebElement date_picker;
	public void selectDate(String date) throws InterruptedException
	{
		date_picker.sendKeys(date, Keys.ENTER);
		Thread.sleep(3000);
	}
	
	@FindBy(css=".ui-menu-item>a")
	private List<WebElement> menus_txt;
	
	@FindBy(css="textarea#txtItemCodeName")
	private WebElement itemcodetext;
	public void itemCode(String itemcode) throws InterruptedException
	{
		itemcodetext.sendKeys(itemcode);
		Thread.sleep(2000);
     List<WebElement> elements = driver.findElements(By.cssSelector("li[role=menuitem]>a")); //> is used when we need immediate child element
		
		for(int i=0; i<elements.size(); i++) {
			if(elements.get(i).getText().startsWith(itemcode)) {
				elements.get(i).click();
				break;
			}
		}

	}
	
	@FindBy(css="input#btnAddPartial")
	private WebElement Add_btn;
	public void clickaddbtn() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(Add_btn));
		Add_btn.click();
	}
	
	public void addItems(List<String> items) throws InterruptedException {
		for(String item : items) {
			itemCode(item);
			
			clickaddbtn();
			Thread.sleep(1000);
		}
	}
	
	@FindBy(xpath="//input[@name='Itemcode']/..")
	private List<WebElement> itemCodes_txt;
	
	@FindBy(xpath="//input[@name='StockQuantity']/..")
	private List<WebElement> stockQuantities_txt;
	
	@FindBy(css="#grdFaultyReturnItemDetails a>u")
	private List<WebElement> quantities_link;   
	
	public List<String> getItemCodes(){
		return itemCodes_txt.stream().map(s->s.getText()).toList();
	}
	
	public List<String> getStockQuantities(){
		return stockQuantities_txt.stream().map(s->s.getText()).toList();
	}
	
	public Map<String, String> getStockQuantitiesWithItemCodes(){
		Map<String, String> stockQuantitiesWithItemCodes = new LinkedHashMap<>();
		for(int i=0; i<stockQuantities_txt.size(); i++) {
			try {
				stockQuantitiesWithItemCodes.put(itemCodes_txt.get(i).getText(), stockQuantities_txt.get(i).getText());
			}catch(StaleElementReferenceException ex) {
				System.out.println(ex);
			}
		}
		return stockQuantitiesWithItemCodes;
	}
	
	public List<WebElement> getQuantitiesLink(){
		return quantities_link;
	}
	
	@FindBy(css="input#btnADDTCItem")
	private WebElement addtcbtn;
	public void addTcButton() throws InterruptedException
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(2));
		wait.until(ExpectedConditions.elementToBeClickable(addtcbtn));
		addtcbtn.click();
	}
	
	@FindBy(css="input#txtTCCode")
	private WebElement tc_code;
	public void tcCodeNo(String tccode)
	{
		tc_code.sendKeys(tccode);
	}
	
	@FindBy(css="input#txtTCSerialNo")
	private WebElement tc_sl_nu;
	public void tcSlNo(String tcslnumber)
	{
		tc_sl_nu.sendKeys(tcslnumber);
	}
	
	@FindBy(css="input#txtManufactureDate")
	private WebElement tc_manufacture_date;
	public void TcmanufactureDate(String manufacturedate)
	{
		tc_manufacture_date.sendKeys(manufacturedate);
	}
	
	@FindBy(css="select#ddlManfucture")
	private WebElement manufacturer_dropdown;
	public void manufacturerDropdown(String dropdown)
	{
		Select se=new Select(manufacturer_dropdown);
		se.selectByVisibleText(dropdown);
	}
	
	@FindBy(css="select#ddlCapacity")
	private WebElement capacity_dropdown;
	public void capacityDropdown(String catdropdown)
	{
		Select se=new Select(capacity_dropdown);
		se.selectByVisibleText(catdropdown);
	}
	
	@FindBy(css="input#txtWarrantyPeriodTemp")
	private WebElement Warranty_period;
	public void warrantyDate(String warrantydate) throws InterruptedException
	{
//		Warranty_period.sendKeys(warrantydate);
		Warranty_period.click();
		Thread.sleep(2000);
		warranttycurrent_date.click();
	}
	
	@FindBy(css=".ui-state-highlight")
	private WebElement warranttycurrent_date;
	
	
	@FindBy(css="input#txtTCName")
	private WebElement tc_name;
	public void tcName(String tcname) throws InterruptedException
	{
		Thread.sleep(5000);
		tc_name.sendKeys(tcname);
	}
	
	@FindBy(css="select#ddlWOTimelineEntryType")
	private WebElement warranty_timeline;
	public void warrantyTimeLine(String warrtime)
	{
		Select se = new Select(warranty_timeline);
		se.selectByVisibleText(warrtime);
	}
	
	@FindBy(css="input#txtWOTimeLineEntry")
	private WebElement warranty_time;
	public void warrantyTime(String warrantytl)
	{
		warranty_time.sendKeys(warrantytl);
	}
	
	@FindBy(css="input#btnADDTC")
	private WebElement warrantytime_add;
	public void warrantyTimeAddbtn()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(warrantytime_add));
		warrantytime_add.click();
	}
	
	@FindBy(css="button#btnTCAdd")
	private WebElement tcdetailsadd_btn;
	public void tcDetailsAddBtn()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(tcdetailsadd_btn));
		tcdetailsadd_btn.click();
	}
	
	@FindBy(css="input#btnSave")
	private WebElement tcsave;
	public void tcSaveBtn()
	{
		tcsave.click();
	}
    
}
