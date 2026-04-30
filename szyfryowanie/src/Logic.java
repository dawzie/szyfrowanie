import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Logic {

    public static boolean registerUser(String login, String password) throws Exception {
        List<String> users = IO.readUsers();
        for (String line : users) {
            String[] parts = line.split(":");
            if (parts[0].equals(login)) {
                System.out.println("Użytkownik już istnieje.");
                return false;
            }
        }
        String salt = Crypto.generateSalt();
        String hash = Crypto.hashPassword(password, salt);
        IO.saveUser(login, hash, salt);
        System.out.println("Zarejestrowano użytkownika: " + login);
        return true;
    }

    public static boolean loginUser(String login, String password) throws Exception {
        List<String> users = IO.readUsers();
        for (String line : users) {
            String[] parts = line.split(":");
            if (parts[0].equals(login)) {
                String hash = Crypto.hashPassword(password, parts[2]);
                if (hash.equals(parts[1])) {
                    System.out.println("Zalogowano jako: " + login);
                    return true;
                }
            }
        }
        System.out.println("Błędny login lub hasło.");
        return false;
    }

    public static void saveNote(String message, String key) throws Exception {
        String encrypted = Crypto.encrypt(message, key);
        IO.saveEncryptedNote(encrypted);
        System.out.println("Notatka zapisana do pliku notatka.enc.");
    }

    public static String loadNote(String key) throws Exception {
        String encrypted = IO.loadEncryptedNote();
        if (encrypted == null) {
            System.out.println("Brak zapisanej notatki.");
            return null;
        }
        return Crypto.decrypt(encrypted, key);
    }

    public static void searchInNote(String decryptedNote, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(decryptedNote);

        System.out.println("Wyniki wyszukiwania dla: " + regex);
        boolean found = false;
        while (matcher.find()) {
            System.out.println("  Znaleziono: " + matcher.group());
            found = true;
        }
        if (!found) System.out.println("  Brak wyników.");
    }
}