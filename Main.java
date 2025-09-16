public class Main {
    public static void main(String[] args) {
        System.out.println("👋 Hola, soy la IA Copilot");

        Cliente cliente = new Cliente("Ricardo Gómez", "202312345");
        Consulta consulta = new Consulta("Consulta médica general", 30, 75.0);

        System.out.println("\n📅 Agendando cita para " + cliente.getNombre());
        consulta.realizar();

        System.out.println("\n📋 Resumen de atención:");
        System.out.println(consulta.resumen());
    }
}