


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BootsTest {
    private WebDriver driver;
    Boots BT;
    @BeforeMethod
    public void get() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.test2.boots.com/");
        BT = new Boots(driver);
    }
    @Test
    public void test(){
        BT.test1("perfume");
        BT.test2();
        BT.submit();
        BT.Addcart();
        BT.totalCart();
        BT.check();
        BT.username("test@xyz.com");
        BT.password("Chetan0903");
        BT.Login();
        BT.check();
//        BT.guestsign();
//        BT.guestnext();
//        BT.FirstName("itachi");
//        BT.LastName("uchiha");
//        BT.Email("test@aaa.com");
//        BT.PhoneNum("1234567890");
//        BT.profileSubmit();
//        BT.Location();
//        BT.Location1();
//        BT.Location2("NG90 1BS");
//        BT.card();
//        BT.Name("xyz");
        BT.addone();
        BT.giftcard("5000127324538");
        BT.Pin("17861141");
//        BT.cardSubmit();
        BT.placeOrder();
    }


    @AfterMethod
    public void close(){
        try {
            Thread.sleep(3000);
//            driver.quit();
        }catch(InterruptedException e){
            System.out.println(e);
        }
    }
}
