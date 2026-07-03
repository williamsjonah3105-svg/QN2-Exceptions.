import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderFixed {
    public static void main(String[] args) {
        // The resource (BufferedReader) is declared inside the parentheses.
        // It MUST implement AutoCloseable (which BufferedReader does).
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.println(line);
            // No explicit close() is needed!
            // Java automatically calls br.close() here, even if an exception is thrown.
        } catch (IOException e) {
            // We must catch IOException because FileReader and readLine throw it.
            e.printStackTrace();
        }
    }
}