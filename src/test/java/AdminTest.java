import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AdminTest {
    private WebDriver driver;
    private String LOGIN_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private String USERNAME = "Admin";
    private String PASSWORD = "admin123";

    @BeforeTest()
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(LOGIN_URL);
        Thread.sleep(5000);
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(USERNAME);


        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys(PASSWORD);

        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();
        Thread.sleep(10000);// Đợi load trang web

//        Chuyển sang trang admin
        WebElement menu = driver.findElement(By.xpath("//span[text()='Admin']"));
        menu.click();
        Thread.sleep(50000);
    }

    @Test()
    public void titleAdminDisplay() throws InterruptedException {
//        //h6[text()='Dashboard']
        WebElement dashboardTitle = driver.findElement(By.xpath("//h6[text()='Admin']"));
        Assert.assertTrue(dashboardTitle.isDisplayed(), "Tiêu đề Admin không hiển thị");

        WebElement userDropdown = driver.findElement(By.className("oxd-topbar-header-breadcrumb-module"));
        Assert.assertTrue(userDropdown.isDisplayed(), "Dropdown không hiển thị");
    }
    @Test()
    public void titleUserManagementDisplay() throws InterruptedException {
//        //h6[text()='Dashboard']
        WebElement dashboardTitle = driver.findElement(By.xpath("//h6[text()='User Management']"));
        Assert.assertTrue(dashboardTitle.isDisplayed(), "Tiêu đề User Management không hiển thị");

        WebElement userDropdown = driver.findElement(By.className("oxd-topbar-header-breadcrumb-module"));
        Assert.assertTrue(userDropdown.isDisplayed(), "Dropdown không hiển thị");
    }

    @Test
    public void testSearchForm() throws InterruptedException {

//    <div data-v-957b4417="" class="oxd-input-group__label-wrapper"><!---->
//    <label data-v-30ff22b1="" data-v-957b4417="" class="oxd-label">Username
//            </label>
//</div>
//<div data-v-957b4417="" class="">
//    <input data-v-1f99f73c="" class="oxd-input oxd-input--active">
//</div>

//     label[text()='Username']/../following-sibling
//        following-sibling: Tìm thẻ kề với thẻ đang xét
        WebElement usernameInput = driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div//input"));
//        Assert.assertTrue(usernameInput.isDisplayed());
       usernameInput.sendKeys("Admin");
//        usernameInput.sendKeys("Ashwin");

//        Click button Search
        WebElement searchButton = driver.findElement(By.xpath("//button[@type='submit']"));
        searchButton.click();

//        frontend sẽ call API tơi Backend để render list data => Cần có thời gian chờ
        Thread.sleep(5000);

//        Kiểm tra
//        Bước 1: Tìm thẻ chưa kết quả trả về sau khi Click button Search
//        Bước 2: Kiểm tra có hiển thị lên browser
//        WebElement searchResult = driver.findElement(By.xpath("//div[@class='oxd-table-card']//div[contains(text(), 'Admin')]"));
        WebElement searchResult = driver.findElement(By.xpath("//div[@class='oxd-table-card']//div[contains(text(), 'Admin')]"));
    }


        @AfterTest()
        public void tearDown () {
            if (driver != null) {
                driver.quit();
            }
        }
    }
