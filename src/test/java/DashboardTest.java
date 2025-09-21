import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DashboardTest {
    private WebDriver driver;
    private String DASHBOAR_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
    private String LOGIN_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private String USERNAME = "Admin";
    private String PASSWORD = "admin123";

    @BeforeTest
    public void setUp() throws InterruptedException{
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
//        Login trước khi tets dashboard
        driver.get(LOGIN_URL);
        Thread.sleep(5000);
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(USERNAME);

        WebElement passwordInput = driver.findElement(By.name("password"));
       passwordInput.sendKeys(PASSWORD);

//        Click nút Login
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();
        Thread.sleep(10000);// Đợi load trang web
    }

//    Test 1: Kiểm tra Logo trang Dashboard có hiển thị hay không
    @Test()
    public void testLogoSidebar() throws InterruptedException{
//        Tìm element chứa Logo
//        Lưu ý: Nếu trong element không có infor như Id, name, classname
//        => Tìm element cha liền kề element đang xét
        WebElement logo = driver.findElement(By.className("oxd-brand-banner"));
        Assert.assertTrue(logo.isDisplayed(),"Logo không hiển thị");

//        Testcase 2:
//        Test từng cái menu trong sidebar
        String[] menuItem = {
                "Admin", "Leave", "Time", "Recruitment", "My Info", "Performance",
                "Dashboard", "Drextory", "Maintenance", "Claim", "Buzz"
        };
        for(String menuName: menuItem){
            WebElement menuAdmin = driver.findElement(By.xpath("//span[text()=']" + menuName + "']"));
            Assert.assertTrue(menuAdmin.isDisplayed(), "Menu" + menuName + "Không hiển thị");
        }
//        xpath("//span[containts(text))]")
    }
    @Test()
    public void testHeaderDashboard() throws InterruptedException{
//        //h6[text()='Admin']
        WebElement dashboardTitle = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        Assert.assertTrue(dashboardTitle.isDisplayed(), "Tiêu đề Dashboard không hiển thị");

        WebElement userDropdown= driver.findElement(By.className("oxd-userdropdown-tab"));
        Assert.assertTrue(userDropdown.isDisplayed(), "Dropdown không hiển thị");
    }
    @AfterTest
    public void tearDown(){
        if (driver != null){
            driver.quit();
        }
    }
}
