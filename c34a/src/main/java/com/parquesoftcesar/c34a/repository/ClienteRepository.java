package com.parquesoftcesar.c34a.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.parquesoftcesar.c34a.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
        // select * from cliente where nombre = ?
    Optional<Cliente> findByNombre(String nombre);
    
}