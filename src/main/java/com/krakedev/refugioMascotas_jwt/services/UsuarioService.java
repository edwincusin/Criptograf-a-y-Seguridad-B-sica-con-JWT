package com.krakedev.refugioMascotas_jwt.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.krakedev.refugioMascotas_jwt.entidades.Usuario;
import com.krakedev.refugioMascotas_jwt.repositories.UsuarioRepository;

@Service
public class UsuarioService {

	private final UsuarioRepository repositorio;

	public UsuarioService(UsuarioRepository repositorio) {
		super();
		this.repositorio = repositorio;
	}
	
	public Usuario insertar(Usuario usuario) {
		return repositorio.save(usuario);
	}
	
	public Usuario login(String username, String password) {
	    Optional<Usuario> usuario = repositorio.findByUserName(username);

	    if (usuario.isPresent()) {
	        Usuario u = usuario.get();

	        if (u.getPassword().equals(password)) {
	            return u;
	        }
	    } 
	    return null;
	}
	
	
}
