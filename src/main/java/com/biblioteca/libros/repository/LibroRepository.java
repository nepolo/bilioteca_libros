package com.biblioteca.libros.repository;

import com.biblioteca.libros.model.Libro;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class LibroRepository {

    private final List<Libro> libros = new ArrayList<>();
    private final AtomicLong contadorId = new AtomicLong(1);
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public LibroRepository() {
        // Inicializar libros en memoria (vivos y fallecidos)
        libros.add(new Libro(contadorId.getAndIncrement(), "Cien años de soledad", "Gabriel García Márquez", "español", null)); // vivo
        libros.add(new Libro(contadorId.getAndIncrement(), "El Quijote", "Miguel de Cervantes", "español", 1616)); // fallecido
        libros.add(new Libro(contadorId.getAndIncrement(), "La Odisea", "Homero", "griego", null)); // vivo
    }

    public List<Libro> findAll() {
        return libros;
    }

    public List<Libro> findByTitulo(String titulo) {
        List<Libro> resultados = new ArrayList<>();
        // Buscar en memoria
        for (Libro libro : libros) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(libro);
            }
        }

        // Si no hay resultados, consultar API
        if (resultados.isEmpty()) {
            resultados.addAll(consultarApiGutendex(titulo));
        }

        return resultados;
    }

    private List<Libro> consultarApiGutendex(String titulo) {
        List<Libro> encontrados = new ArrayList<>();
        try {
            String url = "http://gutendex.com/books?search=" + URLEncoder.encode(titulo, "UTF-8");
            System.out.println("Consultando URL: " + url);

            String response = restTemplate.getForObject(url, String.class);
            System.out.println("Respuesta API Gutendex: " + response);

            if (response == null || response.isEmpty()) {
                System.out.println("No se obtuvo respuesta de la API.");
                return encontrados;
            }

            GutendexResponse gutendexResponse = objectMapper.readValue(response, GutendexResponse.class);

            for (GutendexBook book : gutendexResponse.getResults()) {
                String bookTitle = book.getTitle();
                String author = (book.getAuthors() == null || book.getAuthors().isEmpty()) ? "Desconocido"
                        : book.getAuthors().get(0).getName();
                String language = (book.getLanguages() == null || book.getLanguages().isEmpty()) ? "desconocido"
                        : book.getLanguages().get(0);

                // Por defecto autores de API se consideran vivos (anioFallecimiento = null)
                Libro libro = new Libro(contadorId.getAndIncrement(), bookTitle, author, language, null);
                libros.add(libro); // guardar en memoria
                encontrados.add(libro);
            }

        } catch (Exception e) {
            System.out.println("Error al consultar API: " + e.getMessage());
            e.printStackTrace();
        }

        return encontrados;
    }

    // Clases internas para mapear JSON de Gutendex
    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class GutendexResponse {
        private List<GutendexBook> results;

        public List<GutendexBook> getResults() { return results; }
        public void setResults(List<GutendexBook> results) { this.results = results; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class GutendexBook {
        private String title;
        private List<GutendexAuthor> authors;
        private List<String> languages;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public List<GutendexAuthor> getAuthors() { return authors; }
        public void setAuthors(List<GutendexAuthor> authors) { this.authors = authors; }

        public List<String> getLanguages() { return languages; }
        public void setLanguages(List<String> languages) { this.languages = languages; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class GutendexAuthor {
        private String name;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }
}
