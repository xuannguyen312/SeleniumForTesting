package table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class testUItableDemo {
    public static String getTableCellValue(WebDriver driver, String locatorTable, int row, String columnName) {
        String locatorCell = "/tr[%d]/td[count(//table[@id='product']//th[normalize-space()='%s']/preceding-sibling::th) + 1 ]";
        String fullLocatorCell = locatorTable + locatorCell;
        String cellWithColRow = String.format(fullLocatorCell, row, columnName);
        By byCell = By.xpath(cellWithColRow);
        WebElement cellElement = driver.findElement(byCell);
        return cellElement.getText();
    }

    public static String getColumnHeaderName(WebDriver driver, String locatorTable, int colindex) {
        String locatorCell = "/tr[1]/th[%d]";
        String fullLocatorCell = locatorTable + locatorCell;
        String cellWithColRow = String.format(fullLocatorCell, colindex);
        By byCell = By.xpath(cellWithColRow);
        WebElement cellElement = driver.findElement(byCell);
        return cellElement.getText();
    }

}
/*
Cấu trúc chung của bảng
<table>   <!-- bảng -->
  <tr>    <!-- 1 hàng -->
    <td>  <!-- 1 ô -->

table
 └── tbody
     ├── tr (header)
     │    ├── th
     │    ├── th
     │    ├── th
     ├── tr (data row)
     │    ├── td
 */

/*
1/ 1/ Truyền vào data (động) cho số dòng (tr) và xác định tên cột (động) để lấy cell data (td):
//table[@id='product']//tr[%d]/td[count(//table[@id='product']//th[normalize-space()='%s']/preceding-sibling::th) + 1 ]
2/ Truyền vào data cụ thể cho số dòng (tr) và tên header của cột(th):
//table[@id='product']//tr[2]/td[count(//table[@id='product']//th[normalize-space()='Course']/preceding-sibling::th) + 1 ]
3/ Tách Xpath:
3.1/ Truy xuất bảng và hàng: //table[@id='product']//tr[2]
-> Truy xuất bảng có id là "product", tại dòng 2
3.2/ Tìm header chứa "Course"
th[normalize-space()='Course'] → tìm <th> có text = "Course" (sau khi đã trim khoảng trắng)
3.3/ Đếm số cột bên trái "Course"
 count(//table[@id='product']//th[normalize-space()='Course']/preceding-sibling::th)
 -> Đếm trong bảng "product", bao nhiêu "th" (header) là anh em đứng trước của "Course"
 3.4/ +1 để ra đúng vị trí cột
 count(//table[@id='product']//th[normalize-space()='Course']/preceding-sibling::th) + 1
*/