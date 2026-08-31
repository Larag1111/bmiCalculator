import java.util.Scanner;

public class WeekdaySwitch {
    public static void main(String[] args) {

        // Gör så att användaren kan skriva in något
        Scanner scanner = new Scanner(System.in);

        // Frågar användaren efter ett tal
        System.out.print("Skriv ett tal 1-7: ");
        int day = scanner.nextInt();

        // Kollar vilken veckodag talet motsvarar
        String dayName = switch (day) {
            case 1 -> "måndag";
            case 2 -> "tisdag";
            case 3 -> "onsdag";
            case 4 -> "torsdag";
            case 5 -> "fredag";
            case 6 -> "lördag";
            case 7 -> "söndag";
            default -> "ogiltigt tal";
        };

        // Kollar om dagen är vardag eller helg
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "vardag";
            case 6, 7 -> "helg";
            default -> "ogiltig";
        };

        // Skriver ut resultatet
        System.out.println(dayName + " - " + dayType);

        scanner.close();
    }
}