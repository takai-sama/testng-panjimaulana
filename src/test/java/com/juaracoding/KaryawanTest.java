package com.juaracoding;

import org.testng.Assert;
import org.testng.annotations.Test;

public class KaryawanTest {

    @Test
    public void testHitungGajiTotalManager() {
        Karyawan karyawan = new Karyawan("Andi", "Manager", 8000000);
        // Expected: 8,000,000 + 5,000,000 = 13,000,000
        Assert.assertEquals(karyawan.hitungGajiTotal(), 13000000.0, 0.01);
    }

    @Test
    public void testHitungGajiTotalStaff() {
        Karyawan karyawan = new Karyawan("Budi", "Staff", 5000000);
        // Expected: 5,000,000 + 2,000,000 = 7,000,000
        Assert.assertEquals(karyawan.hitungGajiTotal(), 7000000.0, 0.01);
    }

    @Test
    public void testHitungGajiTotalLainnya() {
        Karyawan karyawan = new Karyawan("Chandra", "Intern", 3000000);
        // Expected: 3,000,000 + 0 = 3,000,000
        Assert.assertEquals(karyawan.hitungGajiTotal(), 3000000.0, 0.01);
    }

    @Test
    public void testHitungGajiTotalCaseInsensitive() {
        Karyawan managerLowercase = new Karyawan("Andi", "manager", 8000000);
        Karyawan staffUppercase = new Karyawan("Budi", "STAFF", 5000000);

        Assert.assertEquals(managerLowercase.hitungGajiTotal(), 13000000.0, 0.01);
        Assert.assertEquals(staffUppercase.hitungGajiTotal(), 7000000.0, 0.01);
    }

    @Test
    public void testUpdateGajiValid() {
        Karyawan karyawan = new Karyawan("Deni", "Staff", 5000000);
        karyawan.updateGaji(10); // naik 10%
        // Expected: 5,000,000 * 1.10 = 5,500,000
        Assert.assertEquals(karyawan.getGajiPokok(), 5500000.0, 0.01);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationNullNama() {
        new Karyawan(null, "Staff", 5000000);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationEmptyNama() {
        new Karyawan("", "Staff", 5000000);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationWhitespaceNama() {
        new Karyawan("   ", "Staff", 5000000);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationNullJabatan() {
        new Karyawan("Andi", null, 5000000);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationEmptyJabatan() {
        new Karyawan("Andi", "", 5000000);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationWhitespaceJabatan() {
        new Karyawan("Andi", "   ", 5000000);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testConstructorValidationNegativeGaji() {
        new Karyawan("Andi", "Staff", -1000);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateGajiValidationNegativePercentage() {
        Karyawan karyawan = new Karyawan("Andi", "Staff", 5000000);
        karyawan.updateGaji(-5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSetNamaValidationNull() {
        Karyawan karyawan = new Karyawan("Andi", "Staff", 5000000);
        karyawan.setNama(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSetNamaValidationEmpty() {
        Karyawan karyawan = new Karyawan("Andi", "Staff", 5000000);
        karyawan.setNama("");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSetJabatanValidationNull() {
        Karyawan karyawan = new Karyawan("Andi", "Staff", 5000000);
        karyawan.setJabatan(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSetJabatanValidationEmpty() {
        Karyawan karyawan = new Karyawan("Andi", "Staff", 5000000);
        karyawan.setJabatan("");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSetGajiPokokValidationNegative() {
        Karyawan karyawan = new Karyawan("Andi", "Staff", 5000000);
        karyawan.setGajiPokok(-500);
    }
}
