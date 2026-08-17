public class CamionCarga extends Vehiculo {

    private double capacidadToneladas;


    public CamionCarga(double capacidadToneladas) {
        this.capacidadToneladas = capacidadToneladas;
    }

    public CamionCarga(int anio, String marca, String modelo, String placa, double precioBase, double capacidadToneladas) {
        super(anio, marca, modelo, placa, precioBase);
        this.capacidadToneladas = capacidadToneladas;
    }

    public double getCapacidadToneladas() {
        return capacidadToneladas;
    }

    public void setCapacidadToneladas(double capacidadToneladas) {
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public String toString() {
        return "CamionCarga{" +
                "capacidadToneladas=" + capacidadToneladas +
                '}';
    }
}