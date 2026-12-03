package dvocas10.zadatak1;

import java.util.Objects;

public class Osoba {

    private String imePrezime;
    private String adresa;
    private int telefon;

    public String getImePrezime() {
        return imePrezime;
    }

    public void setImePrezime(String imePrezime) {
        if (imePrezime == null)
            throw new NullPointerException("Ime i prezime ne smeju biti null");
        
        if (imePrezime.isEmpty())
            throw new IllegalArgumentException("Ime i prezime ne smeju biti prazni");

        this.imePrezime = imePrezime;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        if (adresa == null)
            throw new NullPointerException("Adresa ne sme biti null");

        if (adresa.isEmpty())
            throw new IllegalArgumentException("Adresa ne sme biti prazna");

        this.adresa = adresa;
    }

    public int getTelefon() {
        return telefon;
    }

    public void setTelefon(int telefon) {
        if (telefon <= 0)
            throw new IllegalArgumentException("Telefon mora biti veci od nule");

        this.telefon = telefon;
    }

    @Override
    public String toString() {
        return imePrezime + ", " + adresa + ", " + telefon;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Osoba osoba)) return false;

        return Objects.equals(imePrezime, osoba.imePrezime);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(imePrezime);
    }
}
