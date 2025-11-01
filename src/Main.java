import java.io.IOException;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) {
        Path source1 = Paths.get("Файл1.txt");
        Path target1 = Paths.get("Файл1 - копия.txt");
        Path source2 = Paths.get("Файл2.txt");
        Path target2 = Paths.get("Файл2 - копия.txt");

        try {
            long start = System.nanoTime();

            Files.copy(source1, target1, StandardCopyOption.REPLACE_EXISTING);
            Files.copy(source2, target2, StandardCopyOption.REPLACE_EXISTING);

            long duration = System.nanoTime() - start;
            System.out.println("Синхронное копирование завершено за " + (duration / 1_000_000) + " мс");
        } catch (IOException e) {
            System.err.println("Ошибка копирования: " + e.getMessage());
        }
    }
}


