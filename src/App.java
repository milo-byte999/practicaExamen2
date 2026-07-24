import controllers.EmpleadoController;
import data.EmpleadoData;

import java.util.List;
import java.util.Set;
import models.Empleado;

public class App {
    public static void main(String[] args) throws Exception {
        List<Empleado> empleados = EmpleadoData.createEmpleados();
        EmpleadoController controlador = new EmpleadoController();

        Set<Empleado> filtrados = controlador.filtrarYOrdenarEmpleados(empleados, 50.0);
        System.out.println("------ Empleados filtrados y ordenados ------");
        for (Empleado e : filtrados) {
            System.out.println(e);
        }

        System.out.println();

        System.out.println("------ Empleados agrupados por desempeño ------");
        controlador.agruparEmpleadosPorDesempeno(empleados);
    }
    }
}
