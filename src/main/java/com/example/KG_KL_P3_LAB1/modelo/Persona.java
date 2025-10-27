package com.example.KG_KL_P3_LAB1.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.processing.Pattern;

import java.time.LocalDate;

public class Persona {


    @Entity
    @Data
    public class Empleado {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id_empleado;

        @NotBlank(message = "El nombre es obligatorio")
        private String nombre;

        @NotBlank(message = "El apellido es obligatorio")
        private String apellido;

        @NotBlank(message = "El DUI es obligatorio")
        @Size(min = 9, max = 10, message = "El DUI debe tener 9 o 10 caracteres")
        private String dui;

        private String telefono;

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "Debe ser un formato de correo válido")
        private String correo;

        private String direccion;

        private LocalDate fechaContratacion;

        @NotBlank(message = "El puesto es obligatorio")
        private String puesto;


        @PositiveOrZero(message = "El salario debe ser un valor positivo")
        private Double salario;

        @NotBlank(message = "El estado es obligatorio")
        private String estado;
    }
}
