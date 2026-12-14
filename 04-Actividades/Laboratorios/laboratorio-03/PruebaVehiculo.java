public class PruebaVehiculo {
    public static void main(String[] args) {


        //Vehiculo 1
        Vehiculo primerAuto = new Vehiculo();
        primerAuto.marca = "Nissan";
        primerAuto.modelo = "Stanza";
        primerAuto.anio = 1988;
        primerAuto.precio = 20000.0;

        System.out.println("Marca: " + primerAuto.marca);
        System.out.println("Modelo: " + primerAuto.modelo);
        System.out.println("Año: " + primerAuto.anio);
        System.out.println("Precio: " + primerAuto.precio);


        //Vehiculo 2
        Vehiculo segundoAuto = new Vehiculo();
        segundoAuto.marca = "Toyota";
        segundoAuto.modelo = "Corolla";
        segundoAuto.anio = 2020;
        segundoAuto.precio = 25000.0;

        System.out.println("Marca: " + segundoAuto.marca);
        System.out.println("Modelo: " + segundoAuto.modelo);
        System.out.println("Año: " + segundoAuto.anio);
        System.out.println("Precio: " + segundoAuto.precio);

        if (primerAuto.precio > segundoAuto.precio) {
            System.out.println("El vehiculo con precio mas alto es: " + primerAuto.marca);
        }
        if (segundoAuto.precio > primerAuto.precio) {
            System.out.println("El vehiculo con precio mas alto es: " + segundoAuto.marca);
        }
    }
}
