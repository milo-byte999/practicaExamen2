package controllers;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import models.Empleado;

public class EmpleadoController {

    public Set<Empleado> filtrarYOrdenarEmpleados(List<Empleado> empleados, double puntajeMinimo){
        
        Comparator<Empleado> comparador = (e1, e2) -> {

            if(e1.getCodigo().equalsIgnoreCase(e2.getCodigo()) &&
                 Double.compare(e1.getPuntajeDesempeno(), e2.getPuntajeDesempeno()) ==0){
                    return 0;
                 }
            
            int comparacionPuntaje = Double.compare(e2.getPuntajeDesempeno(), e1.getPuntajeDesempeno());
            if(comparacionPuntaje != 0){
                return comparacionPuntaje;
            }

            return e1.getNombre().compareToIgnoreCase(e2.getNombre());
        };

        Set<Empleado> resultado = new TreeSet<>(comparador);

        for(Empleado e: empleados){
            if(e.getPuntajeDesempeno()>= puntajeMinimo){
                resultado.add(e);
            }
        }
        return resultado;
    }

    public Map<String, Set<Empleado>> agruparEmpleadosPorDesempeno(List<Empleado> empleados){
        
        Comparator<Empleado> comparadorInterno = (e1,e2) -> {
            
            if(e1.getCodigo().equalsIgnoreCase(e2.getCodigo()) &&
                 Double.compare(e1.getPuntajeDesempeno(), e2.getPuntajeDesempeno()) ==0){
                    return 0;
                 }
            return e1.getNombre().compareToIgnoreCase(e2.getNombre());
        };

        Map<String, Set<Empleado>> grupos = new TreeMap<>();

        grupos.put("ACEPTABLE", new TreeSet<>(comparadorInterno));
        grupos.put("DEFICIENTE", new TreeSet<>(comparadorInterno));
        grupos.put("EXCELENTE", new TreeSet<>(comparadorInterno));

        for(Empleado e: empleados){

            String categoria;
            double puntaje = e.getPuntajeDesempeno();

            if(puntaje >= 85){
                categoria = "EXCELENTE";
            } else if(puntaje >= 70){
                categoria = "ACEPTABLE";
            } else {
                categoria = "DEFICIENTE";
            }

            grupos.get(categoria).add(e);
        }

        System.out.println(grupos);
        return grupos;
    }

}
