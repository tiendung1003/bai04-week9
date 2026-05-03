public class FilePathHelper {
    public String buildLogPath(String directory, String fileName) {
        // Cố tình code cứng dấu gạch chéo của Windows
        return directory + "\\" + fileName;
    }
}