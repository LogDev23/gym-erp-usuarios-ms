package com.gym.erp.usuariosms.controller;

import com.gym.erp.usuariosms.models.Socio;
import com.gym.erp.usuariosms.service.SocioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

// @RestController es una anotación especial que le dice a Spring que esta clase
// manejará peticiones HTTP y devolverá los datos directamente como JSON.
@RestController
// @RequestMapping establece la URL base para todos los endpoints en esta clase.
// Todas las peticiones a "/api/v1/socios" llegarán aquí.
@RequestMapping("/api/v1/socios")
public class SocioController {

    private final SocioService socioService;

    // Inyectamos el Servicio (el chef) para que el Controlador (el mesero) pueda usarlo.
    public SocioController(SocioService socioService) {
        this.socioService = socioService;
    }

    // --- Endpoints para el CRUD ---

    // POST /api/v1/socios
    // @PostMapping mapea las peticiones HTTP POST a este método. Se usa para crear nuevos recursos.
    // @RequestBody le dice a Spring que tome el JSON del cuerpo de la petición y lo convierta en un objeto Socio.
    @PostMapping
    public ResponseEntity<Socio> crearSocio(@RequestBody Socio socio) {
        Socio nuevoSocio = socioService.saveSocio(socio);
        return new ResponseEntity<>(nuevoSocio, HttpStatus.CREATED); // Devuelve el nuevo socio y un estado 201 (Creado)
    }

    // GET /api/v1/socios
    // @GetMapping mapea las peticiones HTTP GET. Se usa para obtener recursos.
    @GetMapping
    public List<Socio> obtenerTodosLosSocios() {
        return socioService.findAllSocios();
    }

    // GET /api/v1/socios/{id}
    // La parte "{id}" es una variable en la URL.
    // @PathVariable("id") extrae esa variable y la pasa como argumento al método.
    @GetMapping("/{id}")
    public ResponseEntity<Socio> obtenerSocioPorId(@PathVariable UUID id) {
        return socioService.findSocioById(id)
                .map(socio -> new ResponseEntity<>(socio, HttpStatus.OK)) // Si se encuentra, devuelve el socio y un estado 200 (OK)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND)); // Si no, devuelve un estado 404 (No Encontrado)
    }

    // PUT /api/v1/socios/{id}
    // @PutMapping se usa para actualizar un recurso existente.
    @PutMapping("/{id}")
    public ResponseEntity<Socio> actualizarSocio(@PathVariable UUID id, @RequestBody Socio socioDetalles) {
        return socioService.findSocioById(id)
                .map(socioExistente -> {
                    socioExistente.setNombre(socioDetalles.getNombre());
                    socioExistente.setEmail(socioDetalles.getEmail());
                    socioExistente.setTelefono(socioDetalles.getTelefono());
                    socioExistente.setTipoMembresia(socioDetalles.getTipoMembresia());
                    socioExistente.setFechaInicio(socioDetalles.getFechaInicio());
                    socioExistente.setFechaExpiracion(socioDetalles.getFechaExpiracion());
                    socioExistente.setEstado(socioDetalles.getEstado());
                    Socio socioActualizado = socioService.saveSocio(socioExistente);
                    return new ResponseEntity<>(socioActualizado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // DELETE /api/v1/socios/{id}
    // @DeleteMapping se usa para borrar un recurso.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSocio(@PathVariable UUID id) {
        if (socioService.findSocioById(id).isPresent()) {
            socioService.deleteSocio(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Devuelve un estado 204 (Sin Contenido) indicando éxito
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Si no existe, devuelve 404
        }
    }
}