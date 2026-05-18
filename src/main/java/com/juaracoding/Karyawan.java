package com.juaracoding;

public class Karyawan {
    private String nama;
    private String jabatan;
    private double gajiPokok;

    /**
     * Constructor for Karyawan with validation.
     *
     * @param nama      the employee's name (cannot be null, empty, or whitespace-only)
     * @param jabatan   the employee's position (cannot be null, empty, or whitespace-only)
     * @param gajiPokok the base salary (cannot be negative)
     */
    public Karyawan(String nama, String jabatan, double gajiPokok) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karyawan tidak boleh kosong");
        }
        if (jabatan == null || jabatan.trim().isEmpty()) {
            throw new IllegalArgumentException("Jabatan tidak boleh kosong");
        }
        if (gajiPokok < 0) {
            throw new IllegalArgumentException("Gaji pokok tidak boleh negatif");
        }
        this.nama = nama;
        this.jabatan = jabatan;
        this.gajiPokok = gajiPokok;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karyawan tidak boleh kosong");
        }
        this.nama = nama;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        if (jabatan == null || jabatan.trim().isEmpty()) {
            throw new IllegalArgumentException("Jabatan tidak boleh kosong");
        }
        this.jabatan = jabatan;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public void setGajiPokok(double gajiPokok) {
        if (gajiPokok < 0) {
            throw new IllegalArgumentException("Gaji pokok tidak boleh negatif");
        }
        this.gajiPokok = gajiPokok;
    }

    /**
     * Calculates total salary including position allowance:
     * - Manager: + 5,000,000
     * - Staff: + 2,000,000
     * - Others: + 0
     *
     * @return the calculated total salary
     */
    public double hitungGajiTotal() {
        double tunjangan = 0;
        if (jabatan.equalsIgnoreCase("Manager")) {
            tunjangan = 5000000;
        } else if (jabatan.equalsIgnoreCase("Staff")) {
            tunjangan = 2000000;
        }
        return gajiPokok + tunjangan;
    }

    /**
     * Increases the employee's base salary by the specified percentage.
     *
     * @param persentase the increment percentage (must not be negative)
     */
    public void updateGaji(double persentase) {
        if (persentase < 0) {
            throw new IllegalArgumentException("Persentase kenaikan gaji tidak boleh negatif");
        }
        this.gajiPokok = this.gajiPokok * (1 + persentase / 100);
    }
}
