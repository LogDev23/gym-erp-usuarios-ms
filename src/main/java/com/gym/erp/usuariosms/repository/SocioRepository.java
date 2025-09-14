package com.gym.erp.usuariosms.repository;

import com.gym.erp.usuariosms.models.Socio;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SocioRepository extends CassandraRepository<Socio, UUID> {
}