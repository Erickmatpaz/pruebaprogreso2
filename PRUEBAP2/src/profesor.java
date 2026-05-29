import java.util.ArrayList;
import java.util.List;

public class profesor extends Personas{
    private String departamento;
    private double salario;
    private curso curso;


    public profesor(String nombre, int edad, String estado, String departamento, double salario, curso curso){
        super(nombre, edad);
        this.departamento=departamento;
        this.salario=salario;
        this.curso=curso;

    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public curso getCurso() {
        return curso;
    }

    public void setCurso(curso curso) {
        this.curso = curso;
    }
}
