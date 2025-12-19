package checkbox_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class main {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver(); // ✅ KHỞI TẠO driver trên CHROME (Nếu muốn browser khác thì sửa tên lại)
        try {
            //B1: mở full màn hình
            driver.manage().window().maximize();

            //B2: driver.get -> dùng để truy cập vào trang web
            driver.get("https://the-internet.herokuapp.com/checkboxes");

            //B3: Thread.sleep: là lệnh dừng để chờ cho browser load xong data
            Thread.sleep(3000);

            //B4: KHAI BÁO ĐỊA CHỈ ELEMENT -> ĐI TÌM ELEMENT QUA ĐỊA CHỈ -> THAO TÁC VỚI ELEMENT ĐÓ
            //By (khai báo địa chỉ của element) →  findElement (ra lệnh tìm element đó trên web) →  WebElement  → THAO TÁC: click / sendKeys / isSelected
            //B4.1: KHAI BÁO ĐỊA CHỈ ELEMENT
            By bychk = By.xpath("//form[@id='checkboxes']/input[1]");
            //B4.2: RA LỆNH ĐI TÌM ELEMENT QUA ĐỊA CHỈ ĐÃ CUNG CẤP
            WebElement chk = driver.findElement(bychk);
            //B4.3: THAO TÁC VỚI ELEMENT ĐÃ TÌM
            TestCheckBox check = new TestCheckBox();
            check.selectCheckbox(chk,true);
            Thread.sleep(5000);

            //Thực hiện logic với checkbox 2
            By bychk2 = By.xpath("//form[@id='checkboxes']/input[2]");
            WebElement chk2 = driver.findElement(bychk2);
            TestCheckBox check2 = new TestCheckBox();
            check2.selectCheckbox(chk2,false);
            Thread.sleep(5000);

        } catch (Exception e) {
            //capture screenshot luc failed
            //log loi failed
            //clean up
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
            // quit driver session chromedrive.exe
        }

    }
}
