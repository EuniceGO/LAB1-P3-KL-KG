package com.example.KG_KL_P3_LAB1.controlador;

import com.example.KG_KL_P3_LAB1.modelos.Empleado;
import com.example.KG_KL_P3_LAB1.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleado")
public class EmpleadoRestController {

    @Autowired
    private EmpleadoService service;


    @GetMapping("/getEmployees")
    public List<Empleado> findEmployees() {
        return service.findAll();
    }

    @PostMapping("/save")
    public Empleado save(@RequestBody Empleado empleado) {
        return service.save(empleado);
    }

    @GetMapping("/querySalary")
    public List<Empleado> obtenerEmpleadosBySalario(@RequestParam double salario ) {
        return  service.findSalarios(salario);
    }
    @GetMapping("/queryStatus")
    public List<Empleado> obtenerEmpleadosByEstado(@RequestParam String estado ) {
        return service.findEstado(estado);
    }

    @GetMapping("/queryPosition")
    public List<Empleado> obtenerEmpleadosByPuesto(@RequestParam String puesto ) {
        return service.findByPuesto(puesto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        int reult = service.deleteById(id);
        if (reult == 1) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al eliminar el empleado");
    }
}
