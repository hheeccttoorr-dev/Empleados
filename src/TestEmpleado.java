// Clase de prueba
public class TestEmpleado {
    public static void main(String[] args) {

        // Creamos un gerente y un desarrollador y los mostramos
        Gerente gerente = new Gerente("Laura", 2500, "Dirección", 500);
        Desarrollador desarrollador = new Desarrollador("Carlos", 1900, "Informática", "Java");

        gerente.mostrarInformacion();
        desarrollador.mostrarInformacion();

        /*
         * Si los atributos de Empleado fueran protected en vez de private,
         * Gerente podría usarlos directamente, sin getters:
         *   return salario + bono;
         */
    }
}
