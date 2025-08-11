
package com.parquesoftcesar.c34a.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.parquesoftcesar.c34a.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByNombre(String nombre);
    
}