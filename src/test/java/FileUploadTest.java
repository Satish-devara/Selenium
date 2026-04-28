import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileUploadTest {
    
    @Test
    public void checkFileUpload() throws InterruptedException, IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/upload");
        
        // Header Assertion
        WebElement webEle = driver.findElement(By.tagName("h3"));
        Assert.assertEquals("File Uploader", webEle.getText());

        // Setup Path
        String projectRoot = System.getProperty("user.dir");
        String filePath = projectRoot + "/src/test/java/Sample.txt";
        File testFile = new File(filePath);

        // --- SELF-HEALING BLOCK ---
        // If the file is missing, this creates it so the test doesn't fail
        if (!testFile.exists()) {
            System.out.println("File not found at " + filePath + ". Creating it now...");
            // Ensure the directory exists
            testFile.getParentFile().mkdirs(); 
            FileWriter writer = new FileWriter(testFile);
            writer.write("Hello Satish, this is a test file for Selenium!");
            writer.close();
        }
        // ---------------------------

        System.out.println("Uploading file from: " + testFile.getAbsolutePath());

        // Perform Upload
        WebElement chooseFileInput = driver.findElement(By.id("file-upload"));
        chooseFileInput.sendKeys(testFile.getAbsolutePath());
        
        Thread.sleep(1000); // Small pause to see the selection

        driver.findElement(By.id("file-submit")).click();
        Thread.sleep(2000); // Wait for upload to process

        // Final Verification
        String successHeader = driver.findElement(By.tagName("h3")).getText();
        Assert.assertEquals("File Uploaded!", successHeader);

        driver.quit();
    }
}