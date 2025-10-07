package com.praktikum.whitebox.service;

import com.praktikum.whitebox.model.Produk;
import com.praktikum.whitebox.repository.RepositoryProduk;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Unit Test untuk ServiceInventaris dengan Mockito")
class ServiceInventarisTest {

    @Mock
    private RepositoryProduk mockRepo;

    private ServiceInventaris service;
    private Produk produkAktif;

    @BeforeEach
    void setUp() {
        service = new ServiceInventaris(mockRepo);
        produkAktif = new Produk("PROD001", "Laptop Gaming", "Elektronik", 15000000, 10, 5);
        produkAktif.setAktif(true);
    }

    // ✅ -------------------- TAMBAH PRODUK --------------------
    @Test
    @DisplayName("Tambah produk berhasil ketika valid dan belum ada")
    void testTambahProdukBerhasil() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.empty());
        when(mockRepo.simpan(produkAktif)).thenReturn(true);

        boolean result = service.tambahProduk(produkAktif);

        assertTrue(result);
        verify(mockRepo).simpan(produkAktif);
    }

    @Test
    @DisplayName("Tambah produk gagal karena produk null")
    void testTambahProdukGagalProdukNull() {
        boolean result = service.tambahProduk(null);
        assertFalse(result);
        verify(mockRepo, never()).simpan(any());
    }

    @Test
    @DisplayName("Tambah produk gagal karena kode sudah ada")
    void testTambahProdukGagalProdukSudahAda() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));
        boolean result = service.tambahProduk(produkAktif);
        assertFalse(result);
        verify(mockRepo, never()).simpan(any());
    }

    // ✅ -------------------- HAPUS PRODUK --------------------
    @Test
    @DisplayName("Hapus produk gagal karena kode tidak valid")
    void testHapusProdukKodeInvalid() {
        assertFalse(service.hapusProduk(" "));
    }

    @Test
    @DisplayName("Hapus produk gagal karena tidak ditemukan")
    void testHapusProdukTidakDitemukan() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.empty());
        assertFalse(service.hapusProduk("PROD001"));
    }

    @Test
    @DisplayName("Hapus produk gagal karena stok masih ada")
    void testHapusProdukGagalStokMasihAda() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));
        boolean result = service.hapusProduk("PROD001");
        assertFalse(result);
        verify(mockRepo, never()).hapus(anyString());
    }

    @Test
    @DisplayName("Hapus produk berhasil ketika stok = 0")
    void testHapusProdukBerhasil() {
        produkAktif.setStok(0);
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));
        when(mockRepo.hapus("PROD001")).thenReturn(true);

        boolean result = service.hapusProduk("PROD001");

        assertTrue(result);
        verify(mockRepo).hapus("PROD001");
    }

    // ✅ -------------------- CARI PRODUK --------------------
    @Test
    @DisplayName("Cari produk by kode berhasil")
    void testCariProdukByKodeBerhasil() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));
        Optional<Produk> result = service.cariProdukByKode("PROD001");
        assertTrue(result.isPresent());
        assertEquals("PROD001", result.get().getKode());
    }

    @Test
    @DisplayName("Cari produk by kode invalid")
    void testCariProdukByKodeInvalid() {
        Optional<Produk> result = service.cariProdukByKode(" ");
        assertTrue(result.isEmpty());
        verify(mockRepo, never()).cariByKode(anyString());
    }

    @Test
    @DisplayName("Cari produk by nama dan kategori")
    void testCariProdukByNamaDanKategori() {
        List<Produk> produkList = List.of(produkAktif);
        when(mockRepo.cariByNama("Laptop")).thenReturn(produkList);
        when(mockRepo.cariByKategori("Elektronik")).thenReturn(produkList);

        assertEquals(1, service.cariProdukByNama("Laptop").size());
        assertEquals(1, service.cariProdukByKategori("Elektronik").size());
    }

    // ✅ -------------------- UPDATE STOK --------------------
    @Test
    @DisplayName("Update stok berhasil")
    void testUpdateStokBerhasil() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));
        when(mockRepo.updateStok("PROD001", 20)).thenReturn(true);

        boolean result = service.updateStok("PROD001", 20);
        assertTrue(result);
        verify(mockRepo).updateStok("PROD001", 20);
    }

    @Test
    @DisplayName("Update stok gagal karena stok negatif")
    void testUpdateStokNegatif() {
        boolean result = service.updateStok("PROD001", -1);
        assertFalse(result);
    }

    @Test
    @DisplayName("Update stok gagal karena produk tidak ditemukan")
    void testUpdateStokProdukTidakDitemukan() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.empty());
        boolean result = service.updateStok("PROD001", 5);
        assertFalse(result);
        verify(mockRepo, never()).updateStok(anyString(), anyInt());
    }

    // ✅ -------------------- MASUK STOK --------------------
    @Test
    @DisplayName("Masuk stok berhasil")
    void testMasukStokBerhasil() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));
        when(mockRepo.updateStok("PROD001", 15)).thenReturn(true);

        boolean result = service.masukStok("PROD001", 5);

        assertTrue(result);
        verify(mockRepo).updateStok("PROD001", 15);
    }

    @Test
    @DisplayName("Masuk stok gagal karena kode invalid")
    void testMasukStokKodeInvalid() {
        boolean result = service.masukStok(" ", 10);
        assertFalse(result);
    }

    @Test
    @DisplayName("Masuk stok gagal karena produk tidak ditemukan")
    void testMasukStokProdukTidakDitemukan() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.empty());
        boolean result = service.masukStok("PROD001", 5);
        assertFalse(result);
    }

    @Test
    @DisplayName("Masuk stok gagal karena produk non-aktif")
    void testMasukStokProdukNonAktif() {
        produkAktif.setAktif(false);
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));

        boolean result = service.masukStok("PROD001", 5);
        assertFalse(result);
    }

    // ✅ -------------------- KELUAR STOK --------------------
    @Test
    @DisplayName("Keluar stok berhasil")
    void testKeluarStokBerhasil() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));
        when(mockRepo.updateStok("PROD001", 5)).thenReturn(true);

        boolean result = service.keluarStok("PROD001", 5);
        assertTrue(result);
        verify(mockRepo).updateStok("PROD001", 5);
    }

    @Test
    @DisplayName("Keluar stok gagal karena stok kurang")
    void testKeluarStokGagalStokKurang() {
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));
        boolean result = service.keluarStok("PROD001", 20);
        assertFalse(result);
    }

    @Test
    @DisplayName("Keluar stok gagal karena jumlah <= 0")
    void testKeluarStokJumlahTidakValid() {
        boolean result = service.keluarStok("PROD001", 0);
        assertFalse(result);
    }

    @Test
    @DisplayName("Keluar stok gagal karena produk non-aktif")
    void testKeluarStokProdukNonAktif() {
        produkAktif.setAktif(false);
        when(mockRepo.cariByKode("PROD001")).thenReturn(Optional.of(produkAktif));

        boolean result = service.keluarStok("PROD001", 1);
        assertFalse(result);
    }

    // ✅ -------------------- PERHITUNGAN INVENTARIS --------------------
    @Test
    @DisplayName("Hitung total nilai inventaris hanya produk aktif")
    void testHitungTotalNilaiInventaris() {
        Produk p1 = new Produk("A", "Laptop", "Elektronik", 10000, 2, 1);
        Produk p2 = new Produk("B", "Mouse", "Elektronik", 5000, 3, 1);
        Produk p3 = new Produk("C", "Keyboard", "Elektronik", 1000, 5, 1);
        p3.setAktif(false);

        when(mockRepo.cariSemua()).thenReturn(Arrays.asList(p1, p2, p3));

        double expected = (10000 * 2) + (5000 * 3);
        assertEquals(expected, service.hitungTotalNilaiInventaris(), 0.001);
    }

    @Test
    @DisplayName("Hitung total stok hanya produk aktif")
    void testHitungTotalStok() {
        Produk p1 = new Produk("A", "Laptop", "Elektronik", 10000, 2, 1);
        Produk p2 = new Produk("B", "Mouse", "Elektronik", 5000, 3, 1);
        Produk p3 = new Produk("C", "Keyboard", "Elektronik", 1000, 5, 1);
        p3.setAktif(false);

        when(mockRepo.cariSemua()).thenReturn(Arrays.asList(p1, p2, p3));

        assertEquals(5, service.hitungTotalStok());
    }

    // ✅ -------------------- LIST PRODUK KHUSUS --------------------
    @Test
    @DisplayName("Get produk stok menipis")
    void testGetProdukStokMenipis() {
        List<Produk> produkList = Collections.singletonList(produkAktif);
        when(mockRepo.cariProdukStokMenipis()).thenReturn(produkList);

        List<Produk> result = service.getProdukStokMenipis();
        assertEquals(1, result.size());
        verify(mockRepo).cariProdukStokMenipis();
    }

    @Test
    @DisplayName("Get produk stok habis")
    void testGetProdukStokHabis() {
        List<Produk> produkList = Collections.singletonList(produkAktif);
        when(mockRepo.cariProdukStokHabis()).thenReturn(produkList);

        List<Produk> result = service.getProdukStokHabis();
        assertEquals(1, result.size());
        verify(mockRepo).cariProdukStokHabis();
    }
}
