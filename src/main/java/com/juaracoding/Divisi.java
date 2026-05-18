package com.juaracoding;

import java.util.ArrayList;
import java.util.List;

public class Divisi {
    private String namaDivisi;
    private List<Karyawan> daftarKaryawan;

    /**
     * Constructor for Divisi with validation.
     *
     * @param namaDivisi the name of the division (cannot be null, empty, or whitespace-only)
     */
    public Divisi(String namaDivisi) {
        if (namaDivisi == null || namaDivisi.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama divisi tidak boleh kosong");
        }
        this.namaDivisi = namaDivisi;
        this.daftarKaryawan = new ArrayList<>();
    }

    public String getNamaDivisi() {
        return namaDivisi;
    }

    public void setNamaDivisi(String namaDivisi) {
        if (namaDivisi == null || namaDivisi.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama divisi tidak boleh kosong");
        }
        this.namaDivisi = namaDivisi;
    }

    public List<Karyawan> getDaftarKaryawan() {
        return daftarKaryawan;
    }

    /**
     * Adds an employee to the division's employee list.
     *
     * @param karyawan the employee object to add (cannot be null)
     */
    public void tambahKaryawan(Karyawan karyawan) {
        if (karyawan == null) {
            throw new IllegalArgumentException("Objek karyawan tidak boleh null");
        }
        this.daftarKaryawan.add(karyawan);
    }

    /**
     * Returns the total count of employees in this division.
     *
     * @return the number of employees
     */
    public int getJumlahKaryawan() {
        return this.daftarKaryawan.size();
    }
}
