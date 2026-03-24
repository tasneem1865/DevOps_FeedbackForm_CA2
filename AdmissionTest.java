import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdmissionTest {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver",
        "/Users/tasneemsadikot/Documents/chromedriver-mac-arm64-2/chromedriver");

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("file:///Users/tasneemsadikot/Documents/DevOps/index.html");

        // Fill Name
        driver.findElement(By.id("name")).sendKeys("Tasneem Sadikot");

        // Fill Email
        driver.findElement(By.id("email")).sendKeys("tasneem@gmail.com");

        driver.findElement(By.id("mobile")).sendKeys("9876543210");

        // Select Gender
        driver.findElement(By.xpath("//input[@value='Female']")).click();

        driver.findElement(By.id("department")).sendKeys("Computer Science");

        driver.findElement(By.id("feedback")).sendKeys(
        "This course is very helpful and provides great learning experience for students");

        driver.findElement(By.xpath("//button[text()='Submit']")).click();

    }
}
