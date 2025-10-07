package com.praktikum.whitebox.util;

import com.praktikum.whitebox.model.Kategori;
import com.praktikum.whitebox.model.Produk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Unit Test untuk class ValidationUtils")
class ValidationUtilsTest {

    @Test
    @DisplayName("Validasi kode produk - normal, kosong, null, terlalu pendek/panjang")
    void testValidKodeProduk() {
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidKodeProduk("ABC123")); // valid
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidKodeProduk("A1B2C3D4")); // valid batas atas

        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKodeProduk("")); // kosong
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKodeProduk("AB")); // < 3 karakter
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKodeProduk(null)); // null
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKodeProduk("ABCDEFGHIJK")); // > 10 karakter
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKodeProduk("A B C")); // spasi tidak valid
    }

    @Test
    @DisplayName("Validasi nama - normal, pendek, panjang, kosong, null")
    void testValidNama() {
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidNama("Laptop Gaming"));
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidNama("TV LED"));

        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidNama("")); // kosong
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidNama("AB")); // terlalu pendek (<3)
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidNama(null)); // null
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidNama("x".repeat(101))); // > 100 karakter
    }

    @Test
    @DisplayName("Validasi harga, stok, dan stok minimum")
    void testValidHargaDanStok() {
        // Harga
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidHarga(1000));
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidHarga(0));
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidHarga(-1));

        // Stok
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidStok(0)); // boleh nol
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidStok(10));
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidStok(-1));

        // Stok minimum
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidStokMinimum(0));
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidStokMinimum(3));
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidStokMinimum(-1));
    }

    @Test
    @DisplayName("Validasi kategori - deskripsi pendek/panjang/null, objek null")
    void testValidKategori() {
        Kategori kategori = new Kategori("K01", "Elektronik", "Deskripsi singkat");
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidKategori(kategori));

        // Deskripsi terlalu panjang (>500)
        kategori.setDeskripsi("x".repeat(600));
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKategori(kategori));

        // Deskripsi null masih valid
        kategori.setDeskripsi(null);
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidKategori(kategori));

        // Null kategori
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKategori(null));
    }

    @Test
    @DisplayName("Validasi produk - lengkap, null, dan atribut tidak valid")
    void testValidProduk() {
        Produk produkValid = new Produk("P01", "Mouse", "Elektronik", 20000, 10, 5);
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidProduk(produkValid));

        Produk produkNull = null;
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidProduk(produkNull));

        Produk produkKodeInvalid = new Produk("", "Mouse", "Elektronik", 20000, 10, 5);
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidProduk(produkKodeInvalid));

        Produk produkNamaInvalid = new Produk("P02", "", "Elektronik", 20000, 10, 5);
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidProduk(produkNamaInvalid));

        Produk produkKategoriInvalid = new Produk("P03", "Keyboard", "", 20000, 10, 5);
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidProduk(produkKategoriInvalid));

        Produk produkHargaInvalid = new Produk("P04", "Monitor", "Elektronik", 0, 10, 5);
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidProduk(produkHargaInvalid));

        Produk produkStokInvalid = new Produk("P05", "Headset", "Elektronik", 10000, -5, 1);
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidProduk(produkStokInvalid));
    }

    @Test
    @DisplayName("Validasi persentase dan kuantitas - batas bawah, atas, dan luar rentang")
    void testValidPersentaseDanKuantitas() {
        // Persentase valid
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidPersentase(0));
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidPersentase(50));
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidPersentase(100));

        // Persentase invalid
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidPersentase(-1));
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidPersentase(150));

        // Kuantitas valid
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidKuantitas(1));
        assertTrue(com.praktikum.whitebox.util.ValidationUtils.isValidKuantitas(5));

        // Kuantitas invalid
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKuantitas(0));
        assertFalse(com.praktikum.whitebox.util.ValidationUtils.isValidKuantitas(-10));
    }
}
