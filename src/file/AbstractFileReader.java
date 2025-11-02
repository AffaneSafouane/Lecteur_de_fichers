package file;

import java.io.FileInputStream;
import java.io.IOException;

public abstract class AbstractFileReader implements FileReadable {
    protected String filePath;

    public AbstractFileReader(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public String getFilePath() {
        return this.filePath;
    }

    @Override
    public boolean compare(FileReadable other) throws IOException {
        try (FileInputStream fis1 = new FileInputStream(this.filePath);
             FileInputStream fis2 = new FileInputStream(other.getFilePath())) {

            int byte1, byte2;

            do {
                byte1 = fis1.read();
                byte2 = fis2.read();

                if (byte1 != byte2) {
                    return false;
                }
            } while (byte1 != -1);

            return true;
        }
    }

    @Override
    public abstract void displayForward() throws IOException;

    @Override
    public abstract void displayReverseLines() throws IOException;

    @Override
    public abstract void displayPalindromic() throws IOException;
}
