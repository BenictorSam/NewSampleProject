package org.tasks;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Baseclass {

	public static WebDriver driver;
	public static Actions mouse;
	public static Robot keyboard;
	public static Alert alerted;
	public static JavascriptExecutor js;
	public static WebDriver hwindow;
	public static Select s;
	public static WebDriverWait w;
	public static FluentWait<WebDriver> g;
		
		public static void tolaunchbrowser() {
		
			driver =new ChromeDriver();
		}
		
		public static void togiveurl(String url) {

			driver.get(url);		
		}
		
		public static void tomax() {

			driver.manage().window().maximize();
		}
		
		public static void tosendvalue(WebElement element,String input) {

			element.sendKeys(input);
		}
		
		public static void toquit() {

			driver.quit();
		}
		
		public static void toclick(WebElement element) {

			element.click();
		}
		
		//Actions
		
		public static void torightclick(WebElement element) {
			
			mouse.contextClick().perform();
		}
		
		public static void todoubleclick(WebElement element) {

			mouse.doubleClick().perform();
		}
		
		public static void tomove(WebElement element) {

			mouse.moveToElement(element).perform();
		}
		
		public static void todragdrop(WebElement element1,WebElement element2) {

			mouse.dragAndDrop(element1, element2).perform();
		}
		
		public static void toclickandhold(WebElement element) {

			mouse.clickAndHold(element).perform();
		}
		
		public static void tokeyup(CharSequence element) {

			mouse.keyUp(element).perform();
		}
		
		public static void tokeydown(CharSequence element) {

			mouse.keyDown(element).perform();
		}
		 
		//Robot
		
		public static void tokeypress(int element) throws AWTException {
			
			keyboard =new Robot();
			keyboard.keyPress(element);	
		}
		
		public static void tokeyrelease(int element) {

			keyboard.keyRelease(element);
		}
		
		public static void tocliTab() {

			keyboard.keyPress(KeyEvent.VK_TAB);
			keyboard.keyRelease(KeyEvent.VK_TAB);
		}
		
		public static void tocliEnter(WebElement element) throws AWTException {

			keyboard =new Robot();
			keyboard.keyPress(KeyEvent.VK_ENTER);
			keyboard.keyRelease(KeyEvent.VK_ENTER);
		}
		
		public static void tocliEsc() {

			keyboard.keyPress(KeyEvent.VK_ESCAPE);
			keyboard.keyRelease(KeyEvent.VK_ESCAPE);
		}
		
		public static void toclicaps() {

			keyboard.keyPress(KeyEvent.VK_CAPS_LOCK);
			keyboard.keyRelease(KeyEvent.VK_CAPS_LOCK);
		}
		
		public static void tocliUp() {

			keyboard.keyPress(KeyEvent.VK_UP);
			keyboard.keyRelease(KeyEvent.VK_UP);
		}
		
		public static void tocliDown() {

			keyboard.keyPress(KeyEvent.VK_DOWN);
			keyboard.keyRelease(KeyEvent.VK_DOWN);
		}
		
		//Alert
		
		public static void toacceptalert() {

			alerted.accept();
		}
		
		public static void todismissalert() {
			
			alerted.dismiss();
		}
		
		public static void topromtalert(String element) {

			alerted.sendKeys(element);
		}
		
		public static void togettext() {

			alerted.getText();
		}
		
		//Javascript Executor
		
		public static void tojavexesnd(WebElement element,String input) {

			js.executeScript(input, element);
		}
		
		public static void tojavexeclik(WebElement element,String input) {

			js.executeScript(input, element);
		}
		
		//Screenshot
		
		public static void screenshot(String filename) throws IOException {

			TakesScreenshot shot=(TakesScreenshot) driver;
			
			File screenshotAs = shot.getScreenshotAs(OutputType.FILE);
			
			File place = new File("C:\\Users\\DELL\\eclipse-workspace\\Mainnew\\Screenshots\\"+filename+".png");
			
			FileUtils.copyFile(screenshotAs, place);
			
		}
		
		//Frames
		
		public static void toframeint(int value) {

			driver.switchTo().frame(value);
		}
		
		public static void toframestring(String value) {

			driver.switchTo().frame(value);
		}
		
		public static void toframeweb(WebElement element) {

			driver.switchTo().frame(element);
		}
		
		public static void toframeparent() {

			driver.switchTo().parentFrame();
			
		}
		
		//windowHandleing
		
		public static void tohandlewindow() {
			
			hwindow.getWindowHandle();
			
		}
		
		public static void tohandlewindows() {

			hwindow.getWindowHandles();
		}
		
		//dropDown
		
		public static void tobyvalue(String input) {

			s.selectByValue(input);
		}
		
		public static void tobyVisibletext(String input) {

			s.selectByVisibleText(input);
		}
		
		public static void tobyindex(int input) {

			s.selectByIndex(input);
		}
		
		public static void togetoptions() {

			s.getOptions();
		}
		
		
		//waits
		
		public static void toThreadWait(long input) throws InterruptedException {

			Thread.sleep(input);
		}
		
		
		public static void toApplyImplicit(long input) {

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(input));
		}
		
		public static void toWebdriverwait() {

			w=new WebDriverWait(driver, Duration.ofSeconds(10));
					
		}
		
		public static void toApplyWebdriverwait(By input) {

			w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(input));
		}
		
		public static void toFluentWait() {

			FluentWait<WebDriver> g =new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
					.pollingEvery(Duration.ofMillis(200)).ignoring(Throwable.class);
		}
		
		public static void toApplyFluentWait(By input) {

			g.until(ExpectedConditions.visibilityOfElementLocated(input));
		}
		
		
		
		 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

	
	
	

