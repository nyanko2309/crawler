import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class scroller
{

    private WebDriver driver;

    public scroller() {
        // Set the path for the ChromeDriver
        System.setProperty("webdriver.chrome.driver",  "C:/Users/97254/Desktop/java/chromedriver/chromedriver.exe"
);

        // Set up Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Run in headless mode (without GUI)

        driver = new ChromeDriver(options);
    }

    public void scrollDown(String url) {
        try {
            driver.get(url);
            JavascriptExecutor js = (JavascriptExecutor) driver;

            // Scroll multiple times to load more content
            for (int i = 0; i < 5; i++) { // Change 5 to however many times you want to scroll
                js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                Thread.sleep(2000); // Wait for new content to load
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit(); // Close the browser
        }
    }

    // Method to get the page source after scrolling
    public String getPageSource() {
        return driver.getPageSource();
    }



    // Method to close the driver
  //  public void closeDriver() {
     //   if (driver != null) {
        //    driver.quit();
       // }
 //   }

}
