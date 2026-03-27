import java.io.IOException;
import java.io.InputStream;

public class FastScanner {
    private final InputStream in;
    private final byte[] buffer = new byte[1 << 16];
    private int ptr = 0, len = 0;

    FastScanner(InputStream is) {
        in = is;
    }

    private int read() throws IOException {
        if (ptr >= len) {
            len = in.read(buffer);
            ptr = 0;
            if (len <= 0) return -1;
        }
        return buffer[ptr++];
    }

    String next() throws IOException {
        StringBuilder sb = new StringBuilder();
        int c;

        while ((c = read()) != -1 && c <= ' ') {
            // пропускаємо пробіли
        }

        if (c == -1) return null;

        do {
            sb.append((char) c);
            c = read();
        } while (c != -1 && c > ' ');

        return sb.toString();
    }

    int nextInt() throws IOException {
        return Integer.parseInt(next());
    }
}
