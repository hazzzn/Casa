public class Casa {
    private String direccion;

    public Casa(String direccion) {
        this.direccion = direccion;
    }

    // Clase interna NO estática (Inner Class)
    public class Habitacion {
        private String nombre;

        public Habitacion(String nombre) {
            this.nombre = nombre;
        }

        public void imprimir() {
            // Puede acceder directamente al atributo privado 'direccion' de la clase externa Casa
            System.out.println("Habitación: " + nombre + " | Dirección de la casa: " + direccion);
        }
    }

    // Clase anidada ESTÁTICA (Static Nested Class)
    public static class Constructora {
        private String nombre;

        public Constructora(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }

        @Override
        public String toString() {
            return "Constructora: " + nombre;
        }
    }
}
