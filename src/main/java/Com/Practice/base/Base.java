package Com.Practice.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {
   protected WebDriver driver;

   public Base(WebDriver driver){
       this.driver= driver;
   }

   @BeforeMethod
    public void setup(){
       driver=new ChromeDriver();
       driver.get("https://www.ebay.com/");
   }

   @AfterMethod
    public void tearDown(){
       driver.quit();
   }

}
