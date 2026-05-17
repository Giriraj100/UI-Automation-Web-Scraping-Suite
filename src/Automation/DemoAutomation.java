package Automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAutomation {

	public static void main(String[] args) {

		// Create Chrome browser object
		WebDriver driver=new ChromeDriver();

		// Open Google
	   driver.get("https://www.youtube.com");

		// Maximize browser window
		driver.manage().window().maximize();
		// Print page title
		//Print page titile
		System.out.println(driver.getTitle());

		// Close browser
		//driver.quit();
	}
}