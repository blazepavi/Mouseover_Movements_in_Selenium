package mouseovermovement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import reusabilityscnreenshots.Reusabilty_Scnreenshots;
import utility.helper;


public class Mouse_Movement_in_Selenium {

	public static void main(String[] args) throws Exception {
		WebDriver driver = helper.startBrowser("Chrome");
		driver.manage().deleteAllCookies();
		driver.get("https://www.easemytrip.com/");
		
		Reusabilty_Scnreenshots.capturedscreenshots(driver, "1. Luanch EasymyTrip Application");
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//*[@id=\"divSignInPnl\"]/a/span"))).build().perform();
		Thread.sleep(9000);
		
		
		driver.findElement(By.xpath("//*[@id=\"shwlogn\"]/span[1]")).click();
		Reusabilty_Scnreenshots.capturedscreenshots(driver, "2. Logout Easymytrip Application");
		Thread.sleep(9000);
		driver.quit();
		

	}

}
