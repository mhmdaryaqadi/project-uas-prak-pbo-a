package com.uas;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Film> daftarFilm = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();

        boolean running = true;
        while (running) {
            System.out.println("\n=======================================================");
            System.out.println(" SISTEM MANAJEMEN DATABASE PERFILMAN");
            System.out.println("=======================================================");
            System.out.println("[INFO] Total Data: " + daftarFilm.size() + " Film");
            System.out.println("-------------------------------------------------------");
            System.out.println("1. Tampilkan Daftar Film Lengkap");
            System.out.println("2. Cari Film (Judul)");
            System.out.println("3. Genre Film");
            System.out.println("4. Tahun Rilis Film");
            System.out.println("5. Negara Asal Film");
            System.out.println("0. Keluar");
            System.out.print("PERINTAH : ");
            
            int pilihan = 0;
            try {
                pilihan = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[SISTEM] Input harus berupa angka.");
                continue;
            }

            switch (pilihan) {
                case 1: showAllFilms(); break;
                case 2: searchByTitle(); break;
                case 3: filterByGenre(); break;
                case 4: filterByYear(); break;
                case 5: filterByCountry(); break;
                case 0: 
                    System.out.println("[SISTEM] Menutup aplikasi...");
                    running = false; 
                    break;
                default: System.out.println("[SISTEM] Perintah tidak dikenali.");
            }
        }
    }

    //1. TAMPILKAN SEMUA DATA
    static void showAllFilms() {
        if (daftarFilm.isEmpty()) {
            System.out.println("[SISTEM] Database kosong."); return;
        }
        
        System.out.println("\nNO | JUDUL                | NEGARA     | GENRE      | THN  | SKOR | TIPE   | DURASI");
        System.out.println("---------------------------------------------------------------------------------------");
        
        for (int i = 0; i < daftarFilm.size(); i++) {
            Film f = daftarFilm.get(i);
            String tipe = (f instanceof FilmSeries) ? "SERIAL" : "FILM";
            
            System.out.printf("%-2d | %-20s | %-10s | %-10s | %d | %-4.1f | %-6s | %d min\n", 
                (i + 1), 
                potongString(f.getJudul(), 20), 
                potongString(f.getNegara(), 10), 
                potongString(f.getGenre(), 10), 
                f.getTahun(), 
                f.getRating(), 
                tipe, 
                f.hitungTotalDurasi()
            );
        }
        System.out.println("---------------------------------------------------------------------------------------");
    }

    //2. CARI JUDUL (SEARCH)
    static void searchByTitle() {
        System.out.print("Masukkan Kata Kunci Judul: ");
        String key = scanner.nextLine().toLowerCase();
        
        System.out.println("\n--- HASIL PENCARIAN: \"" + key.toUpperCase() + "\" ---");
        boolean found = false;
        System.out.println("JUDUL                | TAHUN | TIPE   | SKOR");
        System.out.println("----------------------------------------------");
        
        for (Film f : daftarFilm) {
            if (f.getJudul().toLowerCase().contains(key)) {
                String tipe = (f instanceof FilmSeries) ? "SERIAL" : "FILM";
                System.out.printf("%-20s | %d  | %-6s | %.1f\n", 
                    potongString(f.getJudul(), 20), f.getTahun(), tipe, f.getRating());
                found = true;
            }
        }
        if (!found) System.out.println("[SISTEM] Judul tidak ditemukan.");
    }

    //3. FILTER GENRE
    static void filterByGenre() {
        System.out.print("Masukkan Kata Kunci Genre: ");
        String key = scanner.nextLine();
        filterLogic(f -> f.getGenre().equalsIgnoreCase(key), "GENRE: " + key.toUpperCase());
    }

    //4. FILTER TAHUN
    static void filterByYear() {
        System.out.print("Masukkan Tahun Rilis: ");
        try {
            int thn = Integer.parseInt(scanner.nextLine());
            filterLogic(f -> f.getTahun() == thn, "TAHUN: " + thn);
        } catch (Exception e) { System.out.println("[SISTEM] Input harus angka."); }
    }

    //5. FILTER NEGARA
    static void filterByCountry() {
        System.out.print("Masukkan Nama Negara: ");
        String key = scanner.nextLine();
        filterLogic(f -> f.getNegara().equalsIgnoreCase(key), "NEGARA: " + key.toUpperCase());
    }

    //Logika Filter
    interface FilterCondition { boolean check(Film f); }
    static void filterLogic(FilterCondition cond, String label) {
        System.out.println("\n--- HASIL FILTER [" + label + "] ---");
        boolean found = false;
        System.out.println("JUDUL                | NEGARA     | GENRE      | SKOR");
        System.out.println("--------------------------------------------------");
        for (Film f : daftarFilm) {
            if (cond.check(f)) {
                System.out.printf("%-20s | %-10s | %-10s | %.1f\n", 
                    potongString(f.getJudul(), 20), 
                    potongString(f.getNegara(), 10),
                    potongString(f.getGenre(), 10), 
                    f.getRating());
                found = true;
            }
        }
        if (!found) System.out.println("[SISTEM] Data tidak ditemukan.");
    }

    //Pemotong Teks biar tabel rapi
    static String potongString(String text, int max) {
        if (text == null) return "-";
        if (text.length() > max) return text.substring(0, max-3) + "..";
        return text;
    }

    //10 DATA FILM
    static void seedData() {
        //1. Film Indonesia (3 Data)
        daftarFilm.add(new FilmSingle("The Raid", "Gareth Evans", "Action", 2011, "Indonesia", 7.6, 101));
        daftarFilm.add(new FilmSingle("Agak Laen", "Muhadkly Acho", "Comedy", 2024, "Indonesia", 7.0, 119));
        daftarFilm.add(new FilmSingle("Pengabdi Setan", "Joko Anwar", "Horror", 2017, "Indonesia", 7.8, 107));

        //2. Film USA (3 Data)
        daftarFilm.add(new FilmSingle("Avengers: Endgame", "Russo Bros", "Action", 2019, "USA", 8.4, 181));
        daftarFilm.add(new FilmSingle("Interstellar", "C. Nolan", "Sci-Fi", 2014, "USA", 8.7, 169));
        daftarFilm.add(new FilmSingle("Joker", "Todd Phillips", "Drama", 2019, "USA", 8.4, 122));

        //3. Serial TV Campuran (4 Data)
        daftarFilm.add(new FilmSingle("Parasite", "Bong Joon-ho", "Drama", 2019, "Korea", 8.5, 132));
        daftarFilm.add(new FilmSeries("Squid Game", "Hwang Dong-hyuk", "Thriller", 2021, "Korea", 8.0, 9, 60));
        daftarFilm.add(new FilmSeries("Stranger Things", "Duffer Bros", "Sci-Fi", 2016, "USA", 8.7, 34, 50));
        daftarFilm.add(new FilmSeries("Money Heist", "Alex Pina", "Crime", 2017, "Spanyol", 8.2, 41, 50));
    }
}