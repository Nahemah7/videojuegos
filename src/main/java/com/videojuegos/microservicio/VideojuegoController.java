package com.videojuegos.microservicio;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// IMPORT ELIMINADO: No lo necesitas si Service está en el mismo paquete
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/juegos")
public class VideojuegoController {

    private final VideojuegoService service;

    // Spring inyecta esto automáticamente
    public VideojuegoController(VideojuegoService service) {
        this.service = service;
    }

    @GetMapping("/listar")
    public List<String> listar() {
        return service.listar();
    }
    @PostMapping("/agregar")
    public String agregar(@RequestBody java.util.Map<String, String> body) {
        String nombre = body.get("nombre");
        service.agregar(nombre);
        return "Juego Añadido";
    }

    @DeleteMapping("/eliminar/{nombre}")
    public String eliminar(@PathVariable String nombre) {
        service.eliminar(nombre);
        return "Juego Eliminado";
    }

    @PutMapping("/modificar")
    public String modificar(@RequestBody java.util.Map<String, String> body) {
        String antiguo = body.get("Antiguo");
        String nuevo = body.get("Nuevo");
        service.modificar(antiguo, nuevo);
        return "Juego Modificado";
    }
    @GetMapping("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre) {
        return service.buscar(nombre);
    }
    
}