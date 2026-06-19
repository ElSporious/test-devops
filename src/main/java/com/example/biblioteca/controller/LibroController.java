package com.example.biblioteca.controller;

import com.example.biblioteca.model.Libro;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class LibroController {
    public ArrayList<Libro> libros;

    public LibroController() {
        this.libros = new ArrayList<>();
    }

    @GetMapping("/libros")
    public ArrayList<Libro> retornarLibros(){
        return this.libros;
    }

    @PostMapping("/libros")
    public void registrarLibro(@RequestBody Libro libro){
        this.libros.add(libro);
    }
}
