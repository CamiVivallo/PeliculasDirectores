
package com.cami.controladores;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControladorPeliculas {

    // guarda el nombre de la película y su director
    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    // constructor que carga las películas en el HashMap
    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");
        listaPeliculas.put("Big Hero 6", "Don Hall");
    }

    // muestra todas las películas disponibles
    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {

        String resultado = "Películas disponibles:<br>";

        for (Map.Entry<String, String> pelicula : listaPeliculas.entrySet()) {
            resultado += pelicula.getKey() + " - Director: "
                    + pelicula.getValue() + "<br>";
        }

        return resultado;
    }

    // busca una película por su nombre
    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(
            @PathVariable("nombre") String nombre) {

        if (listaPeliculas.containsKey(nombre)) {
            return "La película " + nombre
                    + " fue dirigida por "
                    + listaPeliculas.get(nombre) + ".";
        }

        return "La película no se encuentra en nuestra lista.";
    }

    // busca todas las películas de un director
    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(
            @PathVariable("nombre") String nombre) {

        String resultado = "";
        boolean directorEncontrado = false;

        for (Map.Entry<String, String> pelicula : listaPeliculas.entrySet()) {

            if (pelicula.getValue().equalsIgnoreCase(nombre)) {
                resultado += pelicula.getKey() + "<br>";
                directorEncontrado = true;
            }
        }

        if (directorEncontrado) {
            return "Películas dirigidas por " + nombre + ":<br>"
                    + resultado;
        }

        return "No contamos con películas con ese director en nuestra lista.";
    }
}


