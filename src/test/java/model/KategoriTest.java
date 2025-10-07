package com.praktikum.whitebox.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test untuk class Kategori")
class KategoriTest {

    @Test
    @DisplayName("Test konstruktor lengkap, getter dan setter")
    void testConstructorDanGetterSetter() {
        // Konstruktor dengan parameter
        Kategori kategori = new Kategori("K01", "Elektronik", "Peralatan");
        assertEquals("K01", kategori.getKode());
        assertEquals("Elektronik", kategori.getNama());
        assertEquals("Peralatan", kategori.getDeskripsi());
        assertTrue(kategori.isAktif());

        // Setter & perubahan nilai
        kategori.setAktif(false);
        kategori.setNama("Rumah Tangga");
        kategori.setDeskripsi("Deskripsi baru");

        assertFalse(kategori.isAktif());
        assertEquals("Rumah Tangga", kategori.getNama());
        assertEquals("Deskripsi baru", kategori.getDeskripsi());
    }

    @Test
    @DisplayName("Test konstruktor kosong dan setter")
    void testConstructorKosongDanSetter() {
        Kategori kategori = new Kategori();
        kategori.setKode("K02");
        kategori.setNama("Pakaian");
        kategori.setDeskripsi("Deskripsi fashion");
        kategori.setAktif(false);

        assertEquals("K02", kategori.getKode());
        assertEquals("Pakaian", kategori.getNama());
        assertEquals("Deskripsi fashion", kategori.getDeskripsi());
        assertFalse(kategori.isAktif());
    }

    @Test
    @DisplayName("Test equals dan hashCode berdasarkan kode")
    void testEqualsAndHashCode() {
        Kategori k1 = new Kategori("K01", "Elektronik", "A");
        Kategori k2 = new Kategori("K01", "Elektronik", "B");
        Kategori k3 = new Kategori("K02", "Elektronik", "A");

        // Harus sama karena kode sama
        assertEquals(k1, k2);
        assertEquals(k1.hashCode(), k2.hashCode());

        // Harus beda karena kode beda
        assertNotEquals(k1, k3);
        assertNotEquals(k1.hashCode(), k3.hashCode());

        // Pastikan equals tidak error jika dibandingkan dengan null atau objek lain
        assertNotEquals(k1, null);
        assertNotEquals(k1, "String Biasa");
    }

    @Test
    @DisplayName("Test toString berisi informasi penting")
    void testToString() {
        Kategori kategori = new Kategori("K03", "Fashion", "Deskripsi produk");
        String str = kategori.toString();

        assertTrue(str.contains("Fashion"));
        assertTrue(str.contains("K03"));
        assertTrue(str.contains("Deskripsi"));
    }

    @Test
    @DisplayName("Test perubahan status aktif")
    void testAktifFlag() {
        Kategori kategori = new Kategori("K04", "Olahraga", "Alat fitness");
        assertTrue(kategori.isAktif());

        kategori.setAktif(false);
        assertFalse(kategori.isAktif());

        kategori.setAktif(true);
        assertTrue(kategori.isAktif());
    }
}
