public class Empregado {
    private String nome;
    private String departamento;
    private double salario;
    private int anosExperiencia;

    public Empregado(String nome, String departamento, double salario, int anosExperiencia) {
        this.nome = nome;
        this.departamento = departamento;
        this.salario = salario;
        this.anosExperiencia = anosExperiencia;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }

    @Override
    public String toString() {
        return "nome: " + nome + "salário: " + salario + "anosExperiencia: " + anosExperiencia;
    }
}
