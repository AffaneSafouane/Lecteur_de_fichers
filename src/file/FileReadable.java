package file;

import java.io.IOException;

public interface FileReadable {
    String getFilePath();

    void displayForward() throws IOException;

    void displayReverseLines() throws IOException;

    void displayPalindromic() throws IOException;

    boolean compare(FileReadable other) throws IOException;
}
