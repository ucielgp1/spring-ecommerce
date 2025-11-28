package com.merceria.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity	
@Table(name = "detalles")
public class DetalleOrden {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY) //AUTOINCREMENT
		private Integer id;
		private String nombre;
		private double cantidad;
		private double precio;
		private double total;
	
		@OneToOne
		private Orden orden;
		
		@ManyToOne
		private Producto producto;
	
}



