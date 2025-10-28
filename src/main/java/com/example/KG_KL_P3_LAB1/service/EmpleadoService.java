package com.example.KG_KL_P3_LAB1.service;

import com.example.KG_KL_P3_LAB1.interfaces.IEmpleado;
import com.example.KG_KL_P3_LAB1.modelos.Empleado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService {

    @Autowired
    IEmpleado data;

    public List<Empleado> findAll( ){
        return (List<Empleado>) data.findAll();
    }

    public Empleado save(Empleado empleado){
        return data.save(empleado);
    }

    public List<Empleado> findByPuesto(String puesto) {
        return data.findByPuesto(puesto);
    }


    public List<Empleado> findEstado(String estado) {
        return data.findByEstado(estado);
    }


    public List<Empleado> findSalarios(double salario) {

        return  data.findBySalario(salario);
    }


    public int deleteById(Long id) {
        try {
            data.deleteById(id);

            return 1;
        }catch (Exception e){
            return 0;
        }

    }
}
