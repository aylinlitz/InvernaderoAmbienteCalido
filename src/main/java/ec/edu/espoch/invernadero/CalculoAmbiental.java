package ec.edu.espoch.invernadero;

public class CalculoAmbiental {

    private AreaCultivo areaCultivo;
    private SensorClimatico sensorClimatico;
    private double tiempo;
    private double valorCalculado;

    public CalculoAmbiental(AreaCultivo areaCultivo, SensorClimatico sensorClimatico, double tiempo) {
        this.areaCultivo = areaCultivo;
        this.sensorClimatico = sensorClimatico;
        this.tiempo = tiempo;
        this.valorCalculado = calcularValorFuturo();
    }

    public double calcularCambio() {
        return -sensorClimatico.getConstanteCambio()
                * (sensorClimatico.getValorActual() - sensorClimatico.getValorReferencia())
                + sensorClimatico.getEntradaSistema();
    }

    public double calcularValorFuturo() {
        return sensorClimatico.getValorActual() + tiempo * calcularCambio();
    }

    public TipoMedicion getTipoMedicion() {
        return sensorClimatico.getTipoMedicion();
    }

    public double getValorCalculado() {
        return valorCalculado;
    }

    public double getValorActual() {
        return sensorClimatico.getValorActual();
    }

    public String getUnidad() {
        return sensorClimatico.getTipoMedicion().getUnidad();
    }

    public String obtenerAccion() {
        TipoMedicion tipo = sensorClimatico.getTipoMedicion();

        if (tipo == TipoMedicion.TEMPERATURA && sensorClimatico.getValorActual() > 28) {
            return "Activar ventilador y abrir compuerta con el servo";
        }

        if (tipo == TipoMedicion.HUMEDAD_AIRE && sensorClimatico.getValorActual() < 40) {
            return "Activar humidificador";
        }

        if (tipo == TipoMedicion.HUMEDAD_SUELO && sensorClimatico.getValorActual() < 30) {
            return "Activar bomba de riego";
        }

        if (tipo == TipoMedicion.LUZ && sensorClimatico.getValorActual() < 30) {
            return "Encender luz artificial";
        }

        return "Mantener estado normal";
    }

    public void mostrarResultado() {
        System.out.println("------------------------------------------");
        areaCultivo.mostrarArea();
        System.out.println("------------------------------------------");
        sensorClimatico.mostrarSensor();
        System.out.println("Tiempo de simulacion: " + tiempo);
        System.out.println("Cambio estimado: " + calcularCambio() + " " + getUnidad());
        System.out.println("Valor calculado: " + valorCalculado + " " + getUnidad());
        System.out.println("Accion sugerida: " + obtenerAccion());
        System.out.println("------------------------------------------");
    }
}
