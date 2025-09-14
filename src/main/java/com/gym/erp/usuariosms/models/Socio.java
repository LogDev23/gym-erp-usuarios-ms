package com.gym.erp.usuariosms.models;

import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;
import java.time.LocalDate;
import java.util.UUID;

@Table("socios")
public class Socio {

    @PrimaryKey
    private UUID id;

    private String nombre;
    private String email;
    private String telefono;

    @Column("tipo_membresia")
    private String tipoMembresia;

    @Column("fecha_inicio") // <-- Columna corregida
    private LocalDate fechaInicio;

    @Column("fecha_expiracion") // <-- Columna corregida
    private LocalDate fechaExpiracion;

    private String estado;

    // --- Constructores, Getters y Setters ---

    public Socio() {
        if (this.id == null) {
            this.id = UUID.randomUUID();
        }
    }

    // (Aquí abajo van todos tus getters y setters, no es necesario que los cambies)

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getTipoMembresia() { return tipoMembresia; }
    public void setTipoMembresia(String tipoMembresia) { this.tipoMembresia = tipoMembresia; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaExpiracion() { return fechaExpiracion; }
    public void setFechaExpiracion(LocalDate fechaExpiracion) { this.fechaExpiracion = fechaExpiracion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}