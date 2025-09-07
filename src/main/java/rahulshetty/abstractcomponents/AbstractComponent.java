package rahulshetty.abstractcomponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobject.CartPage;
import rahulshettyacademy.pageobject.OrderPage;



public class AbstractComponent{
	WebDriver driver;

public AbstractComponent(WebDriver driver) {
 this.driver=driver;
 PageFactory.initElements(driver, this );
 }
@FindBy(css="[routerlink*='cart']")
WebElement cartHeader;
@FindBy(css="[routerlink*='myorders']")
WebElement orderHeader;
public void waitForElementToAppear(By findBy) {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

}


public void waitForWebElementToAppear(WebElement findBy) {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOf(findBy));

}

public CartPage goToCartPage()
{
	cartHeader.click();
	CartPage cartPage = new CartPage(driver);
	return cartPage;
}
public OrderPage goToOrderPage()
{
	orderHeader.click();
	OrderPage orderPage = new OrderPage (driver);
	return orderPage ;
}
public void waitForElementToDisappear(WebElement ele) throws InterruptedException
{
	Thread.sleep(2000);
//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
//	wait.until(ExpectedConditions.invisibilityOf(ele));

}}
/*public void waitForElementToAppear(By findBy ){
WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(5));
wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));}
 public CartPage goToCartPage() throws InterruptedException {
	 Thread.sleep(5000);
	 cardHeader.click();
	 CartPage cartPage=new CartPage(driver);
	 return cartPage;
	  
 }
public void waitForElementToDisappear(WebElement ele ) {
	
//Thread.sleep(5000);
WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(40 ));
wait.until(ExpectedConditions.invisibilityOf(ele));
}}

/*public class AbstractComponents<CartPage> {
	WebDriver driver;
	public AbstractComponents(WebDriver driver) {
		this.driver=driver;
	}
	@FindBy(css="[routerlink*='cart']")
	WebElement cardHeader;
	
	public void waitforElementToAppear(By findBy) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

	}
	public CartPage goToCartPage() {
		cardHeader.click();
		CartPage cartPage=new CartPage(driver);
		return cartPage;
	
	}
	public void waitforElementToDisappear(WebElement ele) throws InterruptedException {
		//WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		//wait.until(ExpectedConditions.invisibilityOf(ele));
		Thread.sleep(1000);
	}
	
}
public class AbstractComponent {
	
	WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css = "[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement orderHeader;


	public void waitForElementToAppear(By findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}
	
	public void waitForWebElementToAppear(WebElement findBy) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));

	}
	
	public void presenceOfWebElementToAppear(By locator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}
	
	public CartPage goToCartPage()
	{
		cartHeader.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public OrderPage goToOrdersPage()
	{
		orderHeader.click();
		OrderPage orderPage = new OrderPage(driver);
		return orderPage;
	}
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException
	{
		Thread.sleep(2000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
//		wait.until(ExpectedConditions.invisibilityOf(ele));

	}
	
	public void waitForStaleness(WebElement element) {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		 wait.until(ExpectedConditions.stalenessOf(element));
	}

}*/
