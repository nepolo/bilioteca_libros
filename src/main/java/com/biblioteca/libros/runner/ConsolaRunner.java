package com.biblioteca.libros.runner;

import com.biblioteca.libros.service.LibroService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsolaRunner implements ApplicationRunner {

    private final LibroService libroService;

    public ConsolaRunner(LibroService libroService) {
        this.libroService = libroService;
    }

    @Override
    public void run(ApplicationArguments args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== Bienvenido a la Biblioteca ===");
            System.out.println("1- Buscar libro por título");
            System.out.println("2- Listar libros registrados");
            System.out.println("3- Listar autores registrados");
            System.out.println("4- Listar autores vivos en un determinado año");
            System.out.println("5- Listar libros por idioma");
            System.out.println("0- Salir");
            System.out.print("Elija la opción a través de su número: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del libro que desea buscar: ");
                    String titulo = scanner.nextLine();
                    libroService.buscarPorTitulo(titulo)
                            .forEach(System.out::println);
                    break;

                case 2:
                    System.out.println("Lista de libros:");
                    libroService.obtenerTodos().forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("Lista de autores:");
                    libroService.obtenerAutores().forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("Ingrese el año: ");
                    int anio = scanner.nextInt();
                    libroService.autoresVivosEnAnio(anio)
                            .forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("Ingrese el idioma: ");
                    String idioma = scanner.nextLine();
                    libroService.buscarPorIdioma(idioma)
                            .forEach(System.out::println);
                    break;

                case 0:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
