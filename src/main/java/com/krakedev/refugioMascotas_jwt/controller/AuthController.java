package com.krakedev.refugioMascotas_jwt.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.krakedev.refugioMascotas_jwt.entidades.Usuario;
import com.krakedev.refugioMascotas_jwt.services.UsuarioService;
import com.krakedev.refugioMascotas_jwt.utils.JwtUtils;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final UsuarioService servicio;

	public AuthController(UsuarioService servicio) {
		this.servicio = servicio;
	}

	@PostMapping("/registrar")
	public ResponseEntity<?> insertar(@RequestBody Usuario usuario) {
		try {
			Usuario nuevo = servicio.insertar(usuario);

			return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al crear" + e.getMessage());
		}

	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Usuario usuario) {
		try {
			Usuario usuarioLogueado = servicio.login(usuario.getUserName(), usuario.getPassword());

			if (usuarioLogueado != null) {
				String token = JwtUtils.generarToken(usuario.getUserName(), usuario.getRol());
				return ResponseEntity.ok("Login exitoso: \n" + usuarioLogueado + "\n token: " + token);
			}
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales incorrectas");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al logear");
		}

	}

	@GetMapping("/perfil")
	public ResponseEntity<?> perfil(@RequestHeader("Authorization") String authHeader){
		try {
		if(authHeader==null || !authHeader.startsWith("Bearer ")) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token no enviado, formato incorrecto");
			} 
		
		String token=authHeader.replace("Bearer", "");
		
		DecodedJWT jwt=JwtUtils.validarToken(token);
		
		if(jwt==null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Acceso denegado");
		}
		
		String usuario = jwt.getSubject(); // Obtiene el username del token

		String rol = jwt.getClaim("rol").asString(); // Obtiene el rol del token
		
		return ResponseEntity.ok( // Respuesta exitosa
				Map.of("Mensaje", "Bienvenido :", "Usuario", usuario, "Rol", rol, "Estatus",
						"Autenticado Exitosamente"));
		
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
