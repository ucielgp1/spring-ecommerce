package com.merceria.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="usuario")
public class Usuario {

	private Integer id;
	private String nombre;
	private String userName;
	private String email;
	private String direccion;
	private String telefono;
	private String tipo;
	private String password;
	
}
