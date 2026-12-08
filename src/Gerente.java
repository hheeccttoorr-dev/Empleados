// Gerente es un Empleado que además tiene un bono
public class Gerente extends Empleado {

    private double bono;

    public Gerente(String nombre, double salario, String departamento, double bono) {
        super(nombre, salario, departamento);
        this.bono = bono;
    }

    // Salario más bono
    public double calcularSalarioTotal() {
        return getSalario() + bono;
    }

    // Reutiliza el método del padre y añade sus datos
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Bono: " + bono + ", salario total: " + calcularSalarioTotal());
    }
}
