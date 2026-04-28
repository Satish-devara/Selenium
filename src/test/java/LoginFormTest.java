import java.beans.Transient;
import org.junit.Assert;
import org.junit.Test; // Import the JUnit annotation
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;



public class LoginFormTest {
    @Test

    public void checkLoginForm(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        String title = driver.getTitle();
        
        if(title.equals("The Internet")){
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
        
        WebElement webEle = driver.findElement(By.tagName("h2"));
        String header = webEle.getText();

        Assert.assertEquals("Login Page", header);
        
        boolean userNameVisible = driver.findElement(By.id("username")).isDisplayed();
        Assert.assertTrue( "Username field is not visible", userNameVisible);

        boolean passwordVisible = driver.findElement(By.id("password")).isDisplayed();
        Assert.assertTrue( "Password field is not visible", passwordVisible);

        boolean loginButtonVisible = driver.findElement(By.xpath("//button[@type='submit']")).isDisplayed();
        Assert.assertTrue( "Login button is not visible", loginButtonVisible);

        driver.quit();
    }
}
