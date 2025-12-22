package checkbox_demo;

import org.openqa.selenium.WebElement;

public class TestCheckBox {
        public void selectCheckbox (WebElement checkbox, boolean status){
            if (status == true) { // Nếu người dùng truyền vào “true” là ra lệnh cho checkbox phải có trạng thái “được tick”
                if (!checkbox.isSelected()) { // Nếu checkbox chưa được tick
                    checkbox.click(); // Click để tick checkbox
                }
            } else { // Nếu người dùng truyền vào “false” là ra lệnh cho checkbox phải có trạng thái “chưa được tick”
                if (checkbox.isSelected()) {
                    checkbox.click(); // Click để untick checkbox
                }
            }


            // Bản chất của biến status là gì?
            // ✅ status KHÔNG dùng để kiểm tra checkbox hiện tại
            // 👉 status dùng để ra lệnh cho hệ thống:
            /*
            status	Ý nghĩa
            true	Tôi MUỐN checkbox được tick
            false	Tôi MUỐN checkbox không được tick
            📌 Không quan tâm:
            -Checkbox đang tick hay chưa
            -Trạng thái ban đầu là gì */
            //Hàm chỉ điều khiển tick lên checkbox chứ không trả về giá trị nào cả nên không dùng "return"


    }
}
