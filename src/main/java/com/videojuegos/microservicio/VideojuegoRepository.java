package com.videojuegos.microservicio; // Cambio esencial

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class VideojuegoRepository {
    private List<String> juegos = new ArrayList<>();
    
    public VideojuegoRepository() {
        juegos.add("FC");
        juegos.add("God of War");
        juegos.add("Resident Evil");
        juegos.add("Minecraft");
    }

    public List<String> obtenerjuegos() {
        return juegos;
    }
    //METODO AGREGAR

    public void agregarJuegos(String nombre) {
        juegos.add(nombre);
    }

    //Metodo eliminar
    public void eliminarJuego(String nombre) {
        juegos.remove(nombre);
    }
    public void modificarJuego(String antiguo, String nuevo) {
        int index = juegos.indexOf(antiguo);
        if (index != -1) {
            juegos.set(index, nuevo);
        }
    }

    public String buscarJuego(String nombre) {
        if (juegos.contains(nombre)) {
            return nombre;
        }
        return "No encontrado";
    }
}