package com.example.ec1_reydi.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import com.example.ec1_reydi.model.dto.ProductoRequest;
import com.example.ec1_reydi.model.dto.ProductoResponse;
import com.example.ec1_reydi.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }



    @PostMapping
    public ResponseEntity<String> registrar(@RequestBody ProductoRequest request) {
        productoService.registrarProducto(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Producto registrado correctamente");
    }


    @GetMapping
    public ResponseEntity<List<ProductoResponse>> listar() {
        return ResponseEntity.ok(productoService.listarProductos());
    }

}
