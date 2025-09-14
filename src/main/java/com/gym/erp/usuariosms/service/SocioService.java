package com.gym.erp.usuariosms.service;

import com.gym.erp.usuariosms.models.Socio;
import com.gym.erp.usuariosms.repository.SocioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// @Service le dice a Spring que esta clase contiene lógica de negocio
@Service
public class SocioService {

    // 1. DECLARAMOS NUESTRA HERRAMIENTA (el Repositorio)
    // Con 'final' nos aseguramos de que una vez asignada, no se pueda cambiar.
    private final SocioRepository socioRepository;

    // 2. INYECCIÓN DE DEPENDENCIAS POR CONSTRUCTOR
    // Este es el mecanismo mágico de Spring. Cuando Spring crea esta clase (SocioService),
    // ve que necesita un 'SocioRepository' en su constructor.
    // Spring automáticamente busca el Bean (componente) que creamos antes (@Repository)
    // y se lo "inyecta" o "pasa" como argumento.
    public SocioService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    // --- AHORA CREAMOS LOS MÉTODOS QUE USARÁ EL CONTROLADOR ---

    // Método para obtener todos los socios
    public List<Socio> findAllSocios() {
        return socioRepository.findAll();
    }

    // Método para obtener un socio por su ID
    public Optional<Socio> findSocioById(UUID id) {
        // Optional es una forma segura de manejar valores que podrían ser nulos.
        // Si no se encuentra el socio, el Optional estará vacío, evitando errores.
        return socioRepository.findById(id);
    }

    // Método para guardar un nuevo socio o actualizar uno existente
    public Socio saveSocio(Socio socio) {
        // Aquí podríamos añadir lógica de negocio, por ejemplo:
        // if (socioRepository.existsByEmail(socio.getEmail())) {
        //     throw new IllegalStateException("El email ya está en uso.");
        // }
        return socioRepository.save(socio);
    }

    // Método para eliminar un socio
    public void deleteSocio(UUID id) {
        socioRepository.deleteById(id);
    }
}