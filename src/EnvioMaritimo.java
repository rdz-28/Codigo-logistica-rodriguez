public class EnvioMaritimo extends Envio {
    private static final double TARIFA_POR_KM = 800;
    private static final double RECARGO_POR_KG = 1000;

    public EnvioMaritimo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return distancia * TARIFA_POR_KM + peso * RECARGO_POR_KG;
    }
}
