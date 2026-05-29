public class estudiantes extends Personas {
    public int mariculas;
    public double promedio;
    public String estado;

    public estudiantes (String nombre, int edad, int matriculas, double promedio, String estado){
        super(nombre, edad);
        this.mariculas=matriculas;
        this.promedio=promedio;
        this.estado=estado;
    }

    public int getMariculas() {
        return mariculas;
    }

    public void setMariculas(int mariculas) {
        this.mariculas = mariculas;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
