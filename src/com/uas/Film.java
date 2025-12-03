package com.uas;

public abstract class Film {
    protected String judul;
    protected String sutradara;
    protected String genre;
    protected int tahun;
    protected String negara;
    protected double rating;

    public Film(String judul, String sutradara, String genre, int tahun, String negara, double rating) {
        this.judul = judul;
        this.sutradara = sutradara;
        this.genre = genre;
        this.tahun = tahun;
        this.negara = negara;
        this.rating = rating;
    }

    public abstract int hitungTotalDurasi();

    public String getJudul() { return judul; }
    public String getGenre() { return genre; }
    public int getTahun() { return tahun; }
    public String getNegara() { return negara; }
    public double getRating() { return rating; }
    public String getSutradara() { return sutradara; }
}