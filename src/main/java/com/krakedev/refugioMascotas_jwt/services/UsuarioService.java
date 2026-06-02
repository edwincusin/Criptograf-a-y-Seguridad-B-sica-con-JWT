package com.krakedev.refugioMascotas_jwt.services;

import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;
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
		
		String passwordEncriptada = BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt());
		usuario.setPassword(passwordEncriptada);
		return repositorio.save(usuario);
	}
	
	public Usuario login(String username, String password) {
	    Optional<Usuario> usuario = repositorio.findByUserName(username);

	    if (usuario.isPresent()) {
	        Usuario u = usuario.get();
	        
	        boolean passwordCorrecto=BCrypt.checkpw(password,u.getPassword());

	        if (passwordCorrecto) {
	            return u;
	        }
	    } 
	    return null;
	}
	
	
}
