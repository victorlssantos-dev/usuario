package com.javanauta.usuario.business.service;

import com.javanauta.usuario.business.converter.UsuarioConverter;
import com.javanauta.usuario.business.dtos.UsuarioDTO;
import com.javanauta.usuario.infrastructure.Exception.ConflictException;
import com.javanauta.usuario.infrastructure.Exception.ResourceNotFoundException;
import com.javanauta.usuario.infrastructure.entity.Usuario;
import com.javanauta.usuario.infrastructure.repository.UsuarioRepository;
import lombok.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioConverter usuarioConverter;

    public UsuarioDTO salvaUsuario(UsuarioDTO usuarioDTO) {
        verificaEmail(usuarioDTO.getEmail());
        usuarioDTO.setSenha(passwordEncoder.encode(usuarioDTO.getSenha()));
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
        usuario = usuarioRepository.save(usuario); 
        return usuarioConverter.paraUsuarioDTO(usuario);
    }

    public void verificaEmail(String email) {

        if (usuarioRepository.existsByEmail(email)) {
            throw new ConflictException("Esse email já foi cadastrado");
        }

    }

    public UsuarioDTO  buscarUsuarioPorEmail (String email) {
       Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("O Email não foi encontrado: " + email));
       return usuarioConverter.paraUsuarioDTO(usuario);
    }

    public void deletarPorEmail (String email) {
        usuarioRepository.deleteByEmail((email));
    }
}
