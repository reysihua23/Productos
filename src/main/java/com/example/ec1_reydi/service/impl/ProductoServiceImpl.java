package com.example.ec1_reydi.service.impl;

import com.example.ec1_reydi.model.dto.ProductoRequest;
import com.example.ec1_reydi.model.dto.ProductoResponse;
import com.example.ec1_reydi.model.entity.Producto;
import com.example.ec1_reydi.repository.ProductoRepository;
import com.example.ec1_reydi.service.ProductoService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public void registrarProducto(ProductoRequest request) {
        Producto producto = new Producto();
        producto.setNombre(request.getNombre());
        producto.setCategoria(request.getCategoria());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());

        productoRepository.save(producto);
    }

    @Override
    public List<ProductoResponse> listarProductos() {
        List<Producto> productos = productoRepository.findAll();
        List<ProductoResponse> response = new ArrayList<>();

        for (Producto p : productos) {
            ProductoResponse dto = new ProductoResponse();
            dto.setNombre(p.getNombre());
            dto.setCategoria(p.getCategoria());
            dto.setPrecio(p.getPrecio());
            dto.setStock(p.getStock());
            response.add(dto);
        }

        return response;
    }
}

