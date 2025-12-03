package com.uas;

public class FilmSingle extends Film {
    private int durasiMenit;

    public FilmSingle(String judul, String sutradara, String genre, int tahun, String negara, double rating, int durasiMenit) {
        super(judul, sutradara, genre, tahun, negara, rating);
        this.durasiMenit = durasiMenit;
    }

    @Override
    public int hitungTotalDurasi() {
        return durasiMenit;
    }
}