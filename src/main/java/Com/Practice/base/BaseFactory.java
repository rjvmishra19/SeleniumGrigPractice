package Com.Practice.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {
    public static volatile BrowserFactory instance;
    public static ThreadLocal<WebDriver> threadLocal= new ThreadLocal<>();
    private BrowserFactory(){}



    public static BrowserFactory getInstance(String browser){
        if(instance==null){
            synchronized (BrowserFactory.class){
                if(instance==null){
                    instance=new BrowserFactory();
                }

            }
        }

        if(threadLocal.get()==null){
            instance.initBrowser(browser);
        }

        return instance;
    }

    private static void initBrowser(String browser){
       switch (browser){
           case "chrome":
              threadLocal.set(new ChromeDriver());
              break;

           case "edge":
               threadLocal.set(new EdgeDriver());
               break;
           case "firefox":
               threadLocal.set(new FirefoxDriver());
               break;
           default:
               System.out.println("insert valid browser");
               break;
       }
    }


    public static WebDriver getDriver(){
        return threadLocal.get();
    }
    public static void quitBrowser(){
            if(threadLocal.get()!=null){
                threadLocal.get().quit();
                threadLocal.remove();
            }
    }





}
