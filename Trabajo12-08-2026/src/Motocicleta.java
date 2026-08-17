public class Motocicleta extends Vehiculo {

    private int cilindraje;

    public Motocicleta(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public Motocicleta(int anio, String marca, String modelo, String placa, double precioBase, int cilindraje) {
        super(anio, marca, modelo, placa, precioBase);
        this.cilindraje = cilindraje;
    }


    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }


    @Override
    public String toString() {
        return "Motocicleta{" +
                "cilindraje=" + cilindraje +
                '}';
    }
}