package com.shofwansyamil.responsiuts;

public class Main {
    public static void main(String[] args) {
        Elektronik laptop = new Elektronik("Laptop", 15000000, 2);
        Makanan snack = new Makanan("Snack", 15000, "2023-12-30");

        PegawaiTetap budi = new PegawaiTetap("Budi", 5000000, 1000000);
        PegawaiKontrak andi = new PegawaiKontrak("Andi", 3000000, 12);

        laptop.tampilkanInfo();
        System.out.println();
        budi.tampilkanInfo();
        System.out.println();

        // Polimorfisme
        Produk p1 = snack;
        Pegawai p2 = andi;

        p1.tampilkanInfo();
        System.out.println();
        p2.tampilkanInfo();
    }
}

