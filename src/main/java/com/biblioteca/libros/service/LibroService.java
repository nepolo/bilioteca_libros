package com.biblioteca.libros.service;

import com.biblioteca.libros.model.Libro;
import com.biblioteca.libros.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> obtenerTodos() {
        return libroRepository.findAll();
    }

    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.findByTitulo(titulo);
    }

    public List<String> obtenerAutores() {
        // Obtener autores únicos de los libros
        return libroRepository.findAll().stream()
                .map(Libro::getAutor)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> autoresVivosEnAnio(int anio) {
        // Aquí asumimos que tu clase Libro tiene un campo 'anioFallecimiento'
        return libroRepository.findAll().stream()
                .filter(libro -> libro.getAnioFallecimiento() == null || libro.getAnioFallecimiento() >= anio)
                .map(Libro::getAutor)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<Libro> buscarPorIdioma(String idioma) {
        return libroRepository.findAll().stream()
                .filter(libro -> libro.getIdioma().equalsIgnoreCase(idioma))
                .collect(Collectors.toList());
    }
}
