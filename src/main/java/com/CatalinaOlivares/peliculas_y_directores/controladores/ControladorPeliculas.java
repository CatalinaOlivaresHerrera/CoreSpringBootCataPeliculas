package com.CatalinaOlivares.peliculas_y_directores.controladores;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");	
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");		
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");	
        listaPeliculas.put("Big Hero 6", "Don Hall");	
    }

    // Método para obtener todas las películas
    @RequestMapping("")
    public String obtenerTodasLasPeliculas() {
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== Lista de todas las películas ===\n");
        
        for (String pelicula : listaPeliculas.keySet()) {
            resultado.append("- ").append(pelicula).append("\n");
        }
        
        return resultado.toString();
    }

    // Método para obtener una película por nombre
    @RequestMapping("/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable("nombre") String nombre) {
        if (listaPeliculas.containsKey(nombre)) {
            String director = listaPeliculas.get(nombre);
            return "Película: " + nombre + "\nDirector: " + director;
        } else {
            return "La película no se encuentra en nuestra lista.";
        }
    }

    // Método para obtener películas por director
    @RequestMapping("/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable("nombre") String nombreDirector) {
        List<String> peliculasDelDirector = new ArrayList<>();
        
        for (HashMap.Entry<String, String> entry : listaPeliculas.entrySet()) {
            if (entry.getValue().equalsIgnoreCase(nombreDirector)) {
                peliculasDelDirector.add(entry.getKey());
            }
        }
        
        if (peliculasDelDirector.isEmpty()) {
            return "No contamos con películas con ese director en nuestra lista.";
        } else {
            StringBuilder resultado = new StringBuilder();
            resultado.append("=== Películas del director: ").append(nombreDirector).append(" ===\n");
            
            for (String pelicula : peliculasDelDirector) {
                resultado.append("- ").append(pelicula).append("\n");
            }
            
            return resultado.toString();
        }
    }
}