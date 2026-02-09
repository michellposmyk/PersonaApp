import java.util.Objects;
import java.util.Scanner;


public class Persona {
    private String imie;
    private String nazwisko;
    private String opis;

    public Persona(String imie, String nazwisko, String opis) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.opis = opis;
    }


    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public String getOpis() {
        return opis;
    }

    public void setImie(String noweImie) {
        if (noweImie != null && !noweImie.isEmpty()) {
            this.imie = noweImie;
        }

    }

    public void setNazwisko(String noweNazwisko) {
        if (noweNazwisko != null && !noweNazwisko.isEmpty()) {
            this.nazwisko = noweNazwisko;
        }
    }

    public void setOpis(String nowyOpis) {
        if (nowyOpis != null && !nowyOpis.isEmpty()) {
            this.opis = nowyOpis;
        }
    }
}




















