import io.github.bonigarcia.wdm.WebDriverManager;
import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonTest {
    private WebDriver driver;
    private String AMAZON_URL = "https://www.amazon.com/";

    @BeforeTest
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

//        B1: truy cập  vao page amazon
        driver.get(AMAZON_URL);
        WebElement btnContinue = driver.findElement(By.xpath("//button[contains(text(),'Continue')]"));
        btnContinue.click();

        Thread.sleep(3000);
    }

    @Test()
    public void testSearchResults() throws InterruptedException {
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("adidas");

//        c1: enter tu ban phim
//        do search box nằm trong form nên dùng action là submit thay vì click
        searchBox.submit();
        Thread.sleep(2000);

//        Tim span chua text 10,000 results
        WebElement textResults = driver.findElement(By.xpath("//h2[@class='a-size-base a-spacing-small a-spacing-top-small a-text-normal']//span[1]"));
        Assert.assertTrue(textResults.isDisplayed());
//        c2: tim button search trong the input vaf click
    }

    @Test()
    public void testMenOption() throws InterruptedException {
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("adidas");

        WebElement menFilter = driver.findElement(By.xpath("//div[@class='a-checkbox a-checkbox-fancy s-navigation-checkbox aok-float-left']//input"));
        menFilter.click();

        Thread.sleep(3000);

        WebElement womenCategoryText = driver.findElement(By.xpath("WebElement womenCategoryText = driver.findElement(By.xpath(\"//a[contains(@class, 'a-size-base-plus a-color-base a-link-normal s-link-style') and text()=\\\"Women's Footwear\\\"]\"));"));
        Assert.assertTrue(womenCategoryText.isDisplayed());

        WebElement itemResult = driver.findElement(By.xpath("//h2[contains(@class, 'a-size-base-plus a-spacing-none a-color-base a-text-normal')]//span[contains(text(), 'Unisex-Adult Samba Indoor')]"));
        Assert.assertTrue(itemResult.isDisplayed());

    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}