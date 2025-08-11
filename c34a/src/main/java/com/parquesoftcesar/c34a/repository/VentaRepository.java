package com.parquesoftcesar.c34a.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.parquesoftcesar.c34a.model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    Optional<Venta> findByNombre(String nombre);
    
}