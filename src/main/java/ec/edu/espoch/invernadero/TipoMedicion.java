package ec.edu.espoch.invernadero;

public enum TipoMedicion {

    TEMPERATURA("Temperatura", "C"),
    HUMEDAD_AIRE("Humedad del aire", "%"),
    HUMEDAD_SUELO("Humedad del suelo", "%"),
    LUZ("Luz", "%");

    private final String nombre;
    private final String unidad;

    TipoMedicion(String nombre, String unidad) {
        this.nombre = nombre;
        this.unidad = unidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUnidad() {
        return unidad;
    }
}
