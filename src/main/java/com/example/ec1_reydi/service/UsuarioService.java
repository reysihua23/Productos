package com.example.ec1_reydi.service;

import com.example.ec1_reydi.model.entity.Usuario;

public interface UsuarioService {
    Usuario buscarPorUsername(String username);
}
