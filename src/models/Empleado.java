package models;

public class Empleado {

    private String codigo;
    private String nombre;
    private String departamento;
    private double puntajeDesempeno;

    public Empleado(String codigo, String nombre, String departamento, 
        double puntajeDesempeno) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.departamento = departamento;
        this.puntajeDesempeno = puntajeDesempeno;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getPuntajeDesempeno() {
        return puntajeDesempeno;
    }

    public void setPuntajeDesempeno(double puntajeDesempeno) {
        this.puntajeDesempeno = puntajeDesempeno;
    }

    @Override
    public String toString() {
        return "Empleado [codigo=" + codigo + ", nombre=" + nombre + ", departamento=" + departamento
                + ", puntajeDesempeno=" + puntajeDesempeno + "]";
    }
}
