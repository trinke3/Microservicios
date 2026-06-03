package org.example.ejercicio4;

public class Main {
    public static void main(String[] args) {
        System.out.println("Ejercicio 4: Fatura con Polimorfismo y Serialización\n");
        Producto laptop = new Producto("laptop", (double) 1200.00F, 2);
        Producto teclado = new Producto("teclado", (double) 1500.00F, 4);
        Producto monitor = new Producto("monitor", (double) 5200.00F, 2);
        Servicio soporte = new Servicio("Soporte Técnico", (double) 300.00F, 5);
        Servicio desarrollo = new Servicio("Desarrollo de Software", (double) 500.00F, 10);

        Factura factura = new Factura("F001", "Juan Perez");
        factura.agregaritem(laptop);
        factura.agregaritem(teclado);
        factura.agregaritem(monitor);
        factura.agregaritem(soporte);
        factura.agregaritem(desarrollo);
        factura.imprimirFactura();
        factura.serializarItems();

    Pagable [] elementos = new Pagable[]{laptop, teclado,monitor, soporte, desarrollo};

    for (Pagable elemento : elementos){
        System.out.println("\nDescripción: " + elemento.descripcion());
        System.out.println("\nPago a Reslizar: $" + elemento.calcularPago());
    }



    }
}

