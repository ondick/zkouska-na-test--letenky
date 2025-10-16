import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean power = true;
        SpravceLetenek spravceLetenek = new SpravceLetenek();
        while (power) {
            System.out.println("------Menu------");
            System.out.println("1. Pridej letenku");
            System.out.println("2. odeber letenku");
            System.out.println("3. vypis letenky");
            System.out.println("4. najdi letenku podle cisla");
            System.out.println("5. vypis vsech letenek z dane zeme");
            System.out.println("7. ukonci program");
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1:
                    spravceLetenek.addLetenky();
                    break;
                case 2:
                    spravceLetenek.odeberLetenku();
                    break;
                case 3:
                    spravceLetenek.vypisLetenky();
                    break;
                case 4:
                    spravceLetenek.najdiLetenkuPodleCisla();
                    break;
                case 5:
                    spravceLetenek.vypisVsechLetenekPodleZeme();
                    break;
                case 6:

                    break;
                case 7:
                    System.out.println("Ukoncuji program");
                    power = false;
                    break;
            }





        }



    }
}
