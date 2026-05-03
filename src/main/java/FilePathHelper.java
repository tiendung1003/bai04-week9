import java.nio.file.Path;
import java.nio.file.Paths;

public class FilePathHelper {
    public String buildLogPath(String directory, String fileName) {
        // Sử dụng API Paths chuẩn để xử lý đa nền tảng
        Path path = Paths.get(directory, fileName);
        return path.toString();
    }
}