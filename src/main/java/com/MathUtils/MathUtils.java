package com.MathUtils;

// Import các class của SLF4J (Giao diện chuẩn mà Logback sử dụng)
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MathUtils {

    // Khởi tạo đối tượng Logger cho class này
    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);

    public int add(int a, int b) {
        // Thay thế System.out.println bằng logger.info
        // Dấu {} là placeholder, tự động điền giá trị của biến vào, giúp code gọn và an toàn hơn
        logger.info("Bắt đầu thực hiện phép cộng: {} + {}", a, b);

        int result = a + b;

        logger.info("Kết quả là: {}", result);
        return result;
    }
    public void createTempFile() throws java.io.IOException {
        // LỖI: Dùng dấu gạch chéo ngược (\) - Chỉ chạy được trên Windows
        java.io.File file = new java.io.File("target\\temp_data.txt");
        file.createNewFile();
    }
}