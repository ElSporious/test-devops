package com.example.biblioteca;

import com.example.biblioteca.controller.LibroController;
import com.example.biblioteca.model.Libro;
import com.example.biblioteca.model.LibroDigital;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BibliotecaApplication {

    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApplication.class, args);

        LibroController libroController = new LibroController();

        LibroDigital libro = new LibroDigital(1L, "El libro hermoso", "Pedro Picapiedra", true, 100);
        LibroDigital libro2 = new LibroDigital(1L, "El libro medio", "Pedro Rompepiedra", true, 152);
        LibroDigital libro3 = new LibroDigital(1L, "El libro feo", "Pedro Comepiedra", true, 125);

        libroController.registrarLibro(libro);
        libroController.registrarLibro(libro2);
        libroController.registrarLibro(libro3);

        System.out.println("Libros añadidos: "+ libro.getTitulo()+"-"+libro2.getTitulo()+"-"+libro3.getTitulo());
        System.out.println("Los autores de estos libros son los siguientes en orden: "+libro.getAutor() + "-"+ libro2.getAutor()+"-"+libro3.getAutor());
        System.out.println("El peso de cada libro es de: "+ libro.getTamanoMb()+"-"+libro2.getTamanoMb()+"-"+libro3.getTamanoMb());
    }

}
