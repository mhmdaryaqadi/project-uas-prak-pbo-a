package com.uas;

public class FilmSeries extends Film {
    private int jumlahEpisode;
    private int durasiPerEpisode;

    public FilmSeries(String judul, String sutradara, String genre, int tahun, String negara, double rating, int eps, int durEps) {
        super(judul, sutradara, genre, tahun, negara, rating);
        this.jumlahEpisode = eps;
        this.durasiPerEpisode = durEps;
    }

    @Override
    public int hitungTotalDurasi() {
        return jumlahEpisode * durasiPerEpisode;
    }
}