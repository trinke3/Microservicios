package org.example.ejercicio4;

import java.util.List;
import java.util.ArrayList;

public class Factura {
    private String numeroFactura;
    private String cliente;
    private List<Pagable> items;


    public Factura(String numeroFactura, String cliente) {
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
        this.items = new ArrayList<>();
    }

    public void agregaritem(Pagable item) {
        this.items.add(item);
        System.out.println("item agregado:" + item.descripcion());

    }

    public double calculargrandTotal() {
        double grandTotal = (double) 0.0F;

        for (Pagable item : items) {
            grandTotal += item.calcularPago();
        }

        return grandTotal;
    }

    public void imprimirFactura() {
        System.out.println("\n |----------------------------------|");
        System.out.println(" |            FACTURA               |");
        System.out.println("|----------------------------------|");
        System.out.println("\nNúmero de Factura: " + this.numeroFactura);
        System.out.println("Cliente: " + this.cliente);
        System.out.println("items");
        for(Pagable item : items) {
            System.out.println("-" + item.descripcion() + ": $" + item.calcularPago());
        }
        System.out.println("total a Pagar: $" + calculargrandTotal());

        }

    public void serializarItems(){
        System.out.println("\nSerializando Items de la Factura...");
        for(Pagable item : items) {
            System.out.println("-" + item.descripcion() + ": $" + item.calcularPago());
            if (item instanceof Serializable){
                System.out.println(" " + ((Serializable) item).serializar());

            }
        }

    }

    public List<Pagable> getItems() {
        return this.items;
    }

    public String getNumeroFactura(){
        return this.numeroFactura;
    }

    public String getCliente(){
        return this.cliente;
    }


}


