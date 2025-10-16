import java.util.ArrayList;
import java.util.Scanner;

public class SpravceLetenek{
    ArrayList<Letenka> seznamLetenek = new ArrayList<Letenka>();
    Scanner input = new Scanner(System.in);
    public void addLetenky(){
        System.out.println("Mezinarodni(1) nebo domaci(2)?");

        int choice = input.nextInt();
        input.nextLine();
        if(choice==1){

            System.out.println("Napis cislo letenky");
            String cisloLetenky = input.nextLine();
            System.out.println("Napis odletove misto");
            String odletoveMisto = input.nextLine();
            System.out.println("Napis cilove misto");
            String ciloveMisto = input.nextLine();
            System.out.println("Napis datum odletu(DD.MM.YYYY)");
            String datumOdletu = input.nextLine();
            System.out.println("Napis zemi pristani");
            String zemePristani = input.nextLine();
            MezinarodniLetenka mezinarodniLetenka = new MezinarodniLetenka(cisloLetenky,odletoveMisto,ciloveMisto,datumOdletu,zemePristani);
            seznamLetenek.add(mezinarodniLetenka);
        }else if(choice==2){
            System.out.println("Napis cislo letenky");
            String cisloLetenky = input.nextLine();
            System.out.println("Napis odletove misto");
            String odletoveMisto = input.nextLine();
            System.out.println("Napis cilove misto");
            String ciloveMisto = input.nextLine();
            System.out.println("Napis datum odletu(DD.MM.YYYY)");
            String datumOdletu = input.nextLine();
            System.out.println("Napis cislo terminalu");
            int cisloterminalu = input.nextInt();
            input.nextLine();
            DomaciLetenka domaciLetenka = new DomaciLetenka(cisloLetenky,odletoveMisto,ciloveMisto,datumOdletu,cisloterminalu);
            seznamLetenek.add(domaciLetenka);
        }else {System.out.println("Napis cislo 1-2");
        }
    }
    public void odeberLetenku(){
        System.out.println("Napis cislo letenky");
        String cisloLetenky = input.nextLine();
        for(int i=0;i<seznamLetenek.size();i++){
            if(cisloLetenky.equals(seznamLetenek.get(i).getCisloLetenky())){
                System.out.println("Letenka byla uspesne odebrana");
                seznamLetenek.remove(i);
            }else System.out.println("Letenka nebyla nalezena");
        }
    }
    public void vypisLetenky(){
        for(int i=0;i<seznamLetenek.size();i++){
            System.out.println(seznamLetenek.get(i).toString());
        }

    }
    public void najdiLetenkuPodleCisla(){
        System.out.println("Napis cislo letenky");
        String cislo = input.nextLine();
        for(int i=0;i<seznamLetenek.size();i++){
            if(cislo.equals(seznamLetenek.get(i).getCisloLetenky())){
                System.out.println(seznamLetenek.get(i).toString());
            }else System.out.println("Letenka nebyla nalezena");
        }
    }
    public void vypisVsechLetenekPodleZeme(){
        System.out.println("Napis zemi");
        String zeme = input.nextLine();
        for(int i=0;i<seznamLetenek.size();i++){
            if (zeme.equals(seznamLetenek.get(i).getOdletoveMisto())){
                System.out.println(seznamLetenek.get(i).toString());
            }

        }
    }
    public void hromadneMazani(){
        System.out.println("Napis datum ted");
        String datum = input.nextLine();
        for(int i=0;i<seznamLetenek.size();i++){

        }
    }
}
