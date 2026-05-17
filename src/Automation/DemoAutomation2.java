package Automation;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class DemoAutomation2 {
   public static void main(String[] args) {
	   WebDriver driver=new ChromeDriver();
	   driver.get("https://quotes.toscrape.com");
	   List<WebElement> quotes=driver.findElements(By.className("text"));
	   for(WebElement q:quotes) {
		   System.out.println(q.getText());
	   }
	   driver.quit();
   }	
}
