public class Main {
    public static void main(String[] args) {
        // 1. Crear una instancia de Casa y, a partir de ella, una Habitacion
        Casa casa = new Casa("Calle Mayor, 15");
        Casa.Habitacion salon = casa.new Habitacion("Salón");
        salon.imprimir();

        // 2. Crear una Constructora sin necesidad de instanciar ninguna Casa
        Casa.Constructora constructora = new Casa.Constructora("Obras Sur");
        System.out.println(constructora);

    }
}
