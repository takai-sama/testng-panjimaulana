package com.juaracoding;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DivisiTest {

    @Test
    public void testDivisiInitialState() {
        Divisi divisi = new Divisi("IT");
        Assert.assertEquals(divisi.getNamaDivisi(), "IT");
        Assert.assertEquals(divisi.getJumlahKaryawan(), 0);
        Assert.assertNotNull(divisi.getDaftarKaryawan());
    }

    @Test
    public void testTambahKaryawanNormal() {
        Divisi divisi = new Divisi("HRD");
        Karyawan karyawan1 = new Karyawan("Andi", "Manager", 8000000);
        Karyawan karyawan2 = new Karyawan("Budi", "Staff", 5000000);

        divisi.tambahKaryawan(karyawan1);
        Assert.assertEquals(divisi.getJumlahKaryawan(), 1);
        Assert.assertTrue(divisi.getDaftarKaryawan().contains(karyawan1));

        divisi.tambahKaryawan(karyawan2);
        Assert.assertEquals(divisi.getJumlahKaryawan(), 2);
        Assert.assertTrue(divisi.getDaftarKaryawan().contains(karyawan2));
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTambahKaryawanValidationNull() {
        Divisi divisi = new Divisi("Finance");
        divisi.tambahKaryawan(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationNullNamaDivisi() {
        new Divisi(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationEmptyNamaDivisi() {
        new Divisi("");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationWhitespaceNamaDivisi() {
        new Divisi("   ");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSetNamaDivisiValidationNull() {
        Divisi divisi = new Divisi("Marketing");
        divisi.setNamaDivisi(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSetNamaDivisiValidationEmpty() {
        Divisi divisi = new Divisi("Marketing");
        divisi.setNamaDivisi("");
    }
}
