package ec.edu.espoch.invernadero;

public class SensorClimatico {

    protected TipoMedicion tipoMedicion;
    protected double valorActual;
    protected double valorReferencia;
    protected double constanteCambio;
    protected double entradaSistema;

    public SensorClimatico(TipoMedicion tipoMedicion, double valorActual, double valorReferencia,
            double constanteCambio, double entradaSistema) {
        this.tipoMedicion = tipoMedicion;
        this.valorActual = valorActual;
        this.valorReferencia = valorReferencia;
        this.constanteCambio = constanteCambio;
        this.entradaSistema = entradaSistema;
    }

    public TipoMedicion getTipoMedicion() {
        return tipoMedicion;
    }

    public double getValorActual() {
        return valorActual;
    }

    public double getValorReferencia() {
        return valorReferencia;
    }

    public double getConstanteCambio() {
        return constanteCambio;
    }

    public double getEntradaSistema() {
        return entradaSistema;
    }

    public void mostrarSensor() {
        System.out.println("Variable: " + tipoMedicion.getNombre());
        System.out.println("Valor actual: " + valorActual + " " + tipoMedicion.getUnidad());
        System.out.println("Valor de referencia: " + valorReferencia + " " + tipoMedicion.getUnidad());
        System.out.println("Constante de cambio: " + constanteCambio);
        System.out.println("Entrada del sistema: " + entradaSistema);
    }
}
