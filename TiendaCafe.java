public class TiendaCafe {
    public static void main(String[] args) {
        
        Cafe cafe1 = new Cafe("Café de Nariño", "Nariño", 45000, 25.5f);
        Cafe cafe2 = new Cafe("Café Antioqueño", "Antioquia", 38000, 18.0f);
        Cafe cafe3 = new Cafe("Café del Huila", "Huila", 52000, 12.75f);
        
        System.out.println("CAFÉS DISPONIBLES");
        cafe1.mostrarInfo();
        System.out.println();
        cafe2.mostrarInfo();
        System.out.println();
        cafe3.mostrarInfo();
        
        System.out.println("\nPRECIOS TOTALES");
        System.out.println(cafe1.nombre + ": $" + cafe1.calcularPrecioTotal());
        System.out.println(cafe2.nombre + ": $" + cafe2.calcularPrecioTotal());
        System.out.println(cafe3.nombre + ": $" + cafe3.calcularPrecioTotal());
        
        System.out.println("\nACTUALIZAR CANTIDAD");
        cafe1.actualizarCantidad(20.0f);
        System.out.println("Nueva cantidad de " + cafe1.nombre + ": " + cafe1.cantidadEnKilos + " kg");
        
        System.out.println("\nAPLICAR DESCUENTO");
        cafe3.aplicarDescuento(10);
        System.out.println("Nuevo precio de " + cafe3.nombre + ": $" + cafe3.precioPorKilo);
    }
}