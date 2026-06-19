package com.example.biblioteca.model;

public class LibroDigital extends Libro{
    // Atributes
    private Integer tamanoMb;

    // Constructor
    public LibroDigital(Long id, String titulo, String autor, Boolean disponible, Integer tamanoMb) {
        super(id, titulo, autor, disponible);
        this.tamanoMb = tamanoMb;
    }

    // Getter and Setter
    public Integer getTamanoMb() {
        return tamanoMb;
    }

    public void setTamanoMb(Integer tamanoMb) {
        this.tamanoMb = tamanoMb;
    }
}
