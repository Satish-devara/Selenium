
import java.beans.Transient;
import org.junit.Assert;
import org.junit.Test; // Import the JUnit annotation
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import java.util.List;



public class AddButtonTest {
    
    @Test
    public void checkAddButton() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        String title = driver.getTitle();
        Assert.assertEquals("The Internet", title);

        WebElement webEle = driver.findElement(By.tagName("h3"));
        String header = webEle.getText();
        Assert.assertEquals("Add/Remove Elements", header);

        WebElement button = driver.findElement(By.xpath("//button[text()=\"Add Element\"]"));

        boolean addButtonVisible = button.isDisplayed();
        Assert.assertTrue( "Add Element button is not visible", addButtonVisible);

        for(int i = 0; i < 5; i++){
            button.click();
        }

        List<WebElement> deleteButtons = driver.findElements(By.xpath("//button[text()=\"Delete\"]"));
        boolean deleteButtonVisible = !deleteButtons.isEmpty();
        Assert.assertTrue( "Delete button is not visible", deleteButtonVisible);

        for(int i = 0; i < 3; i++){
            List<WebElement> currentDeleteButtons = driver.findElements(By.xpath("//button[text()=\"Delete\"]"));
            if(!currentDeleteButtons.isEmpty()){
                currentDeleteButtons.get(0).click();
            }
            Thread.sleep(1000);
        }
         List<WebElement> currDeleteButtons = driver.findElements(By.xpath("//button[text()=\"Delete\"]"));
        Assert.assertEquals(2, currDeleteButtons.size());
        driver.quit();
    }
}
