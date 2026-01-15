package hu.szamalk.idomok;

public class FaIdom {

    protected double fasuly = 0.8; // kg / dm3

    public double terfogat() {
        return 0;
    }

    public double suly() {
        return terfogat() * fasuly;
    }

    @Override
    public String toString() {
        return "FaIdom{fasuly=" + fasuly + "}";
    }
}
