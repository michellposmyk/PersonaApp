import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Persona> bazaOsob = new ArrayList<>();
        File plik = new File("baza.txt");
        if (plik.exists()) {
            try {
                Scanner skanerPliku = new Scanner(plik);
                while (skanerPliku.hasNextLine()) {
                    String linia = skanerPliku.nextLine();
                    String[] czesci = linia.split(";");
                    bazaOsob.add(new Persona(czesci[0], czesci[1], czesci[2]));

                }
                skanerPliku.close();
            } catch (FileNotFoundException e) {
                System.out.println("Nie odnaleziono pliku");
            }
        }

        boolean kontynuuj = true;
        Scanner czytnik = new Scanner(System.in);
        while (kontynuuj) {

        System.out.println("Co chcesz zrobic?");
        System.out.println("1 - Szukaj osoby");
        System.out.println("2 - Dodaj nowa osobe");
        System.out.println("3 - wyswietl wszystkich");
        System.out.println("4 - zamknij aplikacje");
        int wybor = czytnik.nextInt();
        czytnik.nextLine();
            switch (wybor) {
                case 1:
                    System.out.println("Podaj imie");
                    String imie = czytnik.nextLine().trim();
                    System.out.println("Podaj nazwisko");
                    String nazwisko = czytnik.nextLine().trim();
                    boolean znaleziono = false;

                    for (Persona p : bazaOsob) {
                        if (imie.equalsIgnoreCase(p.getImie()) && nazwisko.equalsIgnoreCase(p.getNazwisko())) {
                            System.out.println(p.getOpis());
                            znaleziono = true;
                        }


                            if (!znaleziono) {
                                System.out.println("nie znaleziono osoby");
                            }
                        }


                    break;
                case 2:
                    System.out.println("Podaj imie:");
                    String noweImie = czytnik.nextLine();
                    System.out.println("Podaj nazwisko:");
                    String noweNazwisko = czytnik.nextLine();
                    System.out.println("Dodaj opis:");
                    String nowyOpis = czytnik.nextLine();
                    bazaOsob.add(new Persona(noweImie, noweNazwisko, nowyOpis));
                    try {
                        FileWriter pisarz = new FileWriter("baza.txt");
                        for (Persona p : bazaOsob) {
                            pisarz.write(p.getImie() + ";" + p.getNazwisko() + ";" + p.getOpis() + "\n");
                        }
                        pisarz.close();
                        System.out.println("Osoba dodana i zapisana w pliku");
                    }
                    catch (IOException e) {
                        System.out.println("Blad zapisu: " + e.getMessage());
                    }

                    System.out.println("Dodano osobe");
                    break;

                case 3:
                    System.out.println("lista wszystkich osob");
                    for (Persona p : bazaOsob) {
                        System.out.println("Imie:"+ p.getImie() + "Nazwisko:" + p.getNazwisko()+" Opis"
                        + p.getOpis());
                    }
                    break;

                case 4:
                    System.out.println("Zamykanie programu");
                    kontynuuj = false;
                    break;



        default:
            System.out.println("Niepoprawny wybor");
            System.out.println("Nacisnij enter by wyjsc");
            czytnik.nextLine();
            czytnik.close();

            }
        }


    }
}


