import java.util.Objects;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        ukol[] ukoly = new ukol[10];
        int i = 0;
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("napis:");
            System.out.println("1 pro pridani ukolu");
            System.out.println("2 pro smazani ukolu");
            System.out.println("3 pro vypsani vsech ukolu");
            String input1 = input.nextLine();

            if (Objects.equals(input1, "exit") || input1.isEmpty()) {
                break;
            } else if (input1.equals("1")) {
                System.out.println("napis nazev:");
                String nazev = input.nextLine();
                System.out.println("napis popis (muzes nechat prazdny):");
                String popis = input.nextLine();
                if (popis.isEmpty()) {
                    popis = " ";
                }
                System.out.println("zadej jmeno autora:");
                String jmenoAutora = input.nextLine();
                System.out.println("zadej poverovanou osobu ukolu (muzes nechat prazdny):");
                String poverovanaOsobaUkolu = input.nextLine();
                if (poverovanaOsobaUkolu.isEmpty()) {
                    poverovanaOsobaUkolu = " ";
                }
//                zapisovani ukolu
                ukol novyUkol = new ukol(nazev, popis, jmenoAutora, poverovanaOsobaUkolu);
                ukoly[i] = novyUkol;


            } else if (input1.equals("2")) {
                System.out.println("napis kolikaty ukol chces smazat");
                int indexInput = input.nextInt();
                if (indexInput > ukoly.length) {
                    System.out.println("tolik ukolu tam neni");
                    continue;
                } else if (ukoly[indexInput] == null) {
                    System.out.println("tam neni zadny ukol");
                    continue;
                }
                ukoly[indexInput] = null;
                for (int j = 0; j < ukoly.length; j++) {
                    if (ukoly[j] == null) {
                        ukoly[j] = ukoly[j - 1];
                    }
                }
            } else if (input1.equals("3")) {
                for (int j = 0; j < ukoly.length; j++) {
                    System.out.print(ukoly[j].toString()+", ");
                }
                System.out.println();
            }
            i++;
        }

    }
}