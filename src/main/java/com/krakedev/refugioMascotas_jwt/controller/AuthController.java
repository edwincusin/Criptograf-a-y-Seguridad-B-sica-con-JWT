package com.krakedev.refugioMascotas_jwt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krakedev.refugioMascotas_jwt.entidades.Usuario;
import com.krakedev.refugioMascotas_jwt.services.UsuarioService;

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
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al crear"+e.getMessage());
		}

	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Usuario usuario) {
		try {
			Usuario usuarioLogueado = servicio.login(usuario.getUserName(), usuario.getPassword());

			if (usuarioLogueado != null) {
				return ResponseEntity.ok("Login exitoso: \n" + usuarioLogueado);
			}
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales incorrectas");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al logear");
		}

	}
}