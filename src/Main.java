import java.util.Scanner;

public class Main {

    // Kompresja
    public static String compress(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder encoded = new StringBuilder();
        int count = 1;

        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                encoded.append(count).append(input.charAt(i - 1));
                count = 1;
            }
        }

        // dodaj ostatnią sekwencję
        encoded.append(count).append(input.charAt(input.length() - 1));

        return encoded.toString();
    }

    // Dekompresja
    public static String decompress(String encoded) {
        if (encoded == null || encoded.isEmpty()) {
            return "";
        }

        StringBuilder decoded = new StringBuilder();
        String countStr = "";

        for (int i = 0; i < encoded.length(); i++) {
            char c = encoded.charAt(i);

            if (Character.isDigit(c)) {
                countStr += c;
            } else {
                int count = Integer.parseInt(countStr);
                decoded.append(String.valueOf(c).repeat(count));
                countStr = "";
            }
        }

        return decoded.toString();
    }

    // Program główny
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=======================");
        System.out.println("  RUN LENGHT ENCODING ");
        System.out.println("=======================");

        while (running) {
            System.out.println("\nWybierz opcję:");
            System.out.println("1. Kompresuj tekst");
            System.out.println("2. Dekompresuj tekst");
            System.out.println("3. Zakończ");
            System.out.print("Twój wybór: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Podaj tekst do skompresowania: ");
                    String input = scanner.nextLine();
                    String compressed = compress(input);
                    System.out.println("Wynik kompresji: " + compressed);
                    break;

                case "2":
                    System.out.print("Podaj tekst do dekompresji (np. 4A3B2C1D2A): ");
                    String encoded = scanner.nextLine();
                    try {
                        String decompressed = decompress(encoded);
                        System.out.println("Wynik dekompresji: " + decompressed);
                    } catch (Exception e) {
                        System.out.println("Błąd: niepoprawny format tekstu do dekompresji!");
                    }
                    break;

                case "3":
                    System.out.println("Zamykanie programu...");
                    running = false;
                    break;

                default:
                    System.out.println("Niepoprawny wybór, spróbuj ponownie.");
                    break;
            }
        }

        scanner.close();
    }
}
