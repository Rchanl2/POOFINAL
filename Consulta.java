public class Consulta {
    private String descripcion;
    private int duracionMinutos;
    private double costo;

    public Consulta(String descripcion, int duracionMinutos, double costo) {
        this.descripcion = descripcion;
        this.duracionMinutos = duracionMinutos;
        this.costo = costo;
    }

    public void realizar() {
        System.out.println("🗂 Preparando consulta...");
        System.out.println("🩺 Ejecutando consulta...");
        System.out.println("📄 Finalizando consulta...");
    }

    public String resumen() {
        return "Servicio: " + descripcion +
                "\nDuración: " + duracionMinutos + " minutos" +
                "\nCosto: Q" + costo;
    }
}