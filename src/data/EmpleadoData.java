package data;

import java.util.ArrayList;
import java.util.List;
import models.Empleado;

public class EmpleadoData {

    private EmpleadoData(){}

     public static List<Empleado> createEmpleados() {
        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("EMP-001", "Sofía Ramírez", "Ventas", 92.5));
        empleados.add(new Empleado("EMP-002", "Diego Castro", "TI", 78.0));
        empleados.add(new Empleado("EMP-003", "Valeria Ponce", "RRHH", 55.0));
        empleados.add(new Empleado("EMP-004", "Andrés Vega", "TI", 88.0));
        empleados.add(new Empleado("EMP-001", "Sofía Ramírez", "Ventas", 92.5)); 
        empleados.add(new Empleado("EMP-005", "Camila Torres", "Ventas", 61.5));
        empleados.add(new Empleado("EMP-006", "Mateo Salas", "TI", 40.0));
        empleados.add(new Empleado("EMP-007", "Isabela Ruiz", "RRHH", 85.0));
        empleados.add(new Empleado("EMP-002", "Diego Castro", "TI", 79.0));

        return empleados;
    }
}
