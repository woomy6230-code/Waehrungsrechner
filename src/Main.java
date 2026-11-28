import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Programmiert von ilyas, Bitte geben ein Betrag in EUR an: ");
        double money = scanner.nextDouble();
        convertToDollars(money);
        convertToYen(money);

    }

    public static void convertToDollars(Double eur) {
        System.out.println("Der Betrag in Dollar ist: " + eur * 1.10);
    }

    public static void convertToYen(Double eur) {
        System.out.println("Der Betrag in Yen ist: " + eur * 174.66);
    }


}