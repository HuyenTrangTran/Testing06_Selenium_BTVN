import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class AirbnbTest {
    private WebDriver driver;
    private String HOME_URL = "https://demo4.cybersoft.edu.vn/";

    @BeforeTest
    public void setUp() throws InterruptedException{
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testHeader() throws InterruptedException{
        driver.get(HOME_URL);
        WebElement logoName = driver.findElement(By.xpath("//span[text()='airbnb']"));
        Assert.assertTrue(logoName.isDisplayed());

//        @class='menu-phone' => Tìm thẻ mà có class='menu-phone' (Tìm tuyệt đối)
//        Nếu thẻ đỏ có nhiều class => contains để tìm class bất kỳ
//        VD: //ul[contains(@class, 'menu-phone')]
        WebElement homeMenu = driver.findElement(By.xpath("//ul[contains(@class, 'menu-phone')]//a[text()='Home']"));
        Assert.assertTrue(homeMenu.isDisplayed());
        Assert.assertEquals(homeMenu.getText(), "Home");

        Thread.sleep(5000);
        WebElement avatarMenu = driver.findElement(By.xpath("//img[@src='https://cdn-icons-png.flaticon.com/512/6596/6596121.png']"));
        Assert.assertTrue(avatarMenu.isDisplayed());
    }

    @Test(description = "test description")
    public void testLocation() {
        List<WebElement> celllocation = driver.findElements(By.xpath("//a[@href='/rooms/ho-chi-minh'])[1]/descendant::*"));
        Assert.assertTrue(!celllocation.isEmpty(), "Location does not display");

    }
    @AfterTest
    public void tearDown(){
        if (driver != null){
            driver.quit();
        }
    }
}





