import org.junit.jupiter.api.Test;
import java.nio.file.Paths;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FilePathHelperTest {

    @Test
    public void testBuildLogPath() {
        FilePathHelper helper = new FilePathHelper();

        // Lấy đường dẫn chuẩn theo hệ điều hành mà code đang chạy trên đó
        String expectedPath = Paths.get("logs", "app.log").toString();
        String actualPath = helper.buildLogPath("logs", "app.log");

        // So sánh
        assertEquals(expectedPath, actualPath,
                "Đường dẫn file phải tương thích với OS hiện tại");
    }
}