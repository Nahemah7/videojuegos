package com.videojuegos.microservicio;

import org.springframework.stereotype.Service;

// IMPORT ELIMINADO: No lo necesitas si Repository está en el mismo paquete
import java.util.List;

@Service
public class VideojuegoService {
    private final VideojuegoRepository repository;

    public VideojuegoService(VideojuegoRepository repository) {
        this.repository = repository;
    }

    public List<String> listar() {
        return repository.obtenerjuegos();
    }

    public void agregar(String nombre) {
        repository.agregarJuegos(nombre);
    }

    public void eliminar(String nombre) {
        repository.eliminarJuego(nombre);

    }

    public void modificar(String antiguo, String nuevo) {
        repository.modificarJuego(antiguo, nuevo);
    }
    public String buscar(String nombre) {
        return repository.buscarJuego(nombre);
    }
}