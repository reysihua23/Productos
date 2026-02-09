package com.example.ec1_reydi.repository;


import com.example.ec1_reydi.model.entity.Producto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Producto producto) {
        entityManager.persist(producto);
    }

    public List<Producto> findAll() {
        return entityManager
                .createQuery("SELECT p FROM Producto p", Producto.class)
                .getResultList();
    }
}

