package com.example.KG_KL_P3_LAB1.interfaces;

import com.example.KG_KL_P3_LAB1.modelos.Empleado;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IEmpleado extends CrudRepository<Empleado, Long> {
    List<Empleado> findByPuesto(String puesto);

    List<Empleado> findByEstado(String estado);

    List<Empleado> findBySalario(double salario);

}


