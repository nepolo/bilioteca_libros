package com.biblioteca.libros.model;

public class Libro {

    private Long id;
    private String titulo;
    private String autor;
    private String idioma;
    private Integer anioFallecimiento; // null si el autor sigue vivo

    // Constructor sin año de fallecimiento (autor vivo)
    public Libro(Long id, String titulo, String autor, String idioma) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.anioFallecimiento = null;
    }

    // Constructor con año de fallecimiento
    public Libro(Long id, String titulo, String autor, String idioma, Integer anioFallecimiento) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.anioFallecimiento = anioFallecimiento;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIdioma() {
        return idioma;
    }

    public Integer getAnioFallecimiento() {
        return anioFallecimiento;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", idioma='" + idioma + '\'' +
                ", anioFallecimiento=" + (anioFallecimiento != null ? anioFallecimiento : "vivo") +
                '}';
    }
}
