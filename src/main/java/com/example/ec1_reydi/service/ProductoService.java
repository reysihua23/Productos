package com.example.ec1_reydi.service;

import com.example.ec1_reydi.model.dto.ProductoRequest;
import com.example.ec1_reydi.model.dto.ProductoResponse;

import java.util.List;

public interface ProductoService {
    void registrarProducto(ProductoRequest request);
    List<ProductoResponse> listarProductos();
}

