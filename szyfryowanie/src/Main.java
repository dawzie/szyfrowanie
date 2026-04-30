import java.util.Scanner;

public class Main {
    private static final String ENCRYPTION_KEY = "12345678901234567890123456789012";

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Szyfrowany Komunikator Plikowy ");
        System.out.println("1. Rejestracja");
        System.out.println("2. Logowanie");
        System.out.print("Wybór: ");
        int choice = Integer.parseInt(scanner.nextLine());

        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print("Hasło: ");
        String password = scanner.nextLine();

        if (choice == 1) {
            Logic.registerUser(login, password);
            return;
        }

        boolean loggedIn = Logic.loginUser(login, password);
        if (!loggedIn) return;

        System.out.println("\n1. Zapisz notatkę");
        System.out.println("2. Odczytaj notatkę");
        System.out.println("3. Szukaj w notatce (Regex)");
        System.out.print("Wybór: ");
        int action = Integer.parseInt(scanner.nextLine());

        if (action == 1) {
            System.out.print("Wpisz wiadomość: ");
            String message = scanner.nextLine();
            Logic.saveNote(message, ENCRYPTION_KEY);

        } else if (action == 2) {
            String note = Logic.loadNote(ENCRYPTION_KEY);
            if (note != null) System.out.println("Odszyfrowana notatka: " + note);

        } else if (action == 3) {
            String note = Logic.loadNote(ENCRYPTION_KEY);
            if (note != null) {
                System.out.print("Podaj wyrażenie regularne: ");
                String regex = scanner.nextLine();
                Logic.searchInNote(note, regex);
            }
        }

        scanner.close();
    }
}