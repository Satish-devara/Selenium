import org.junit.Test; // Import the JUnit annotation
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
public class ABTest {

    @Test // This tells Maven "Run this method"
    public void checkABTestingPage() {
        // Optional: If you don't have chromedriver in your PATH, 
        // you might need System.setProperty here.
        WebDriver driver = new ChromeDriver();
        
        driver.get("https://the-internet.herokuapp.com/abtest");
        String title = driver.getTitle();
        
        if(title.equals("The Internet")){
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
        
        WebElement webEle = driver.findElement(By.tagName("h3"));
        String header = webEle.getText();

        if(header.equals("A/B Test Control")){
            System.out.println("Header Test Passed");
        } else {
            System.out.println("Header Test Failed");
        }
        driver.quit();
    }
}