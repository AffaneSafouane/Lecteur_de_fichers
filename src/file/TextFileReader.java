package file;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TextFileReader extends AbstractFileReader {
    public TextFileReader(String filePath) {
        super(filePath);
    }

    protected List<String> readAllLines() throws IOException {
        List<String> lines = new ArrayList<>();

        try (FileInputStream fileInputStream = new FileInputStream(this.filePath);
             InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(inputStreamReader)) {

            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }

    @Override
    public void displayForward() throws IOException {
        List<String> lines = readAllLines();
        for (String line : lines) {
            System.out.println(line);
        }
    }

    @Override
    public void displayReverseLines() throws IOException {
        List<String> lines = readAllLines();
        Collections.reverse(lines);
        for (String line : lines) {
            System.out.println(line);
        }
    }

    @Override
    public void displayPalindromic() throws IOException {
        List<String> lines = readAllLines();
        for (String line : lines) {
            String reversedLine = new StringBuilder(line).reverse().toString();
            System.out.println(reversedLine);
        }
    }
}
