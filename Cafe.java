public class Cafe {
    String nombre;
    String region;
    double precioPorKilo;
    float cantidadEnKilos;
    
    public Cafe(String nombre, String region, double precio, float cantidad) {
        this.nombre = nombre;
        this.region = region;
        this.precioPorKilo = precio;
        this.cantidadEnKilos = cantidad;
    }
    
    public void mostrarInfo() {
        System.out.println("Café: " + nombre);
        System.out.println("Región: " + region);
        System.out.println("Precio por kilo: $" + precioPorKilo);
        System.out.println("Cantidad: " + cantidadEnKilos + " kg");
    }
    
    public double calcularPrecioTotal() {
        return precioPorKilo * cantidadEnKilos;
    }
    
    public void actualizarCantidad(float nuevaCantidad) {
        cantidadEnKilos = nuevaCantidad;
    }
    
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            double descuento = precioPorKilo * (porcentaje / 100);
            double nuevoPrecio = precioPorKilo - descuento;
            
            System.out.println("Descuento aplicado: " + porcentaje + "%");
            System.out.println("Precio viejo: $" + precioPorKilo);
            System.out.println("Precio nuevo: $" + nuevoPrecio);
            
            precioPorKilo = nuevoPrecio;
        } else {
            System.out.println("Error: El descuento debe ser entre 0 y 100");
        }
    }
}