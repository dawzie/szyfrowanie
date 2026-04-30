import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class IO {

    private static final String USERS_FILE = "users.txt";
    private static final String NOTES_FILE = "notatka.enc";

    public static List<String> readUsers() throws Exception {
        List<String> lines = new ArrayList<>();
        File file = new File(USERS_FILE);
        if (!file.exists()) return lines;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isEmpty()) lines.add(line);
            }
        }
        return lines;
    }

    public static void saveUser(String login, String passwordHash, String salt) throws Exception {
        try (FileWriter writer = new FileWriter(USERS_FILE, true)) {
            writer.write(login + ":" + passwordHash + ":" + salt + "\n");
        }
    }

    public static void saveEncryptedNote(String encryptedData) throws Exception {
        byte[] bytes = encryptedData.getBytes(StandardCharsets.UTF_8);
        try (FileOutputStream fos = new FileOutputStream(NOTES_FILE)) {
            fos.write(bytes);
        }
    }

    public static String loadEncryptedNote() throws Exception {
        File file = new File(NOTES_FILE);
        if (!file.exists()) return null;

        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] bytes = fis.readAllBytes();
            return new String(bytes, StandardCharsets.UTF_8);
        }
    }
}