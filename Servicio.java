package org.example.ejercicio4;

public class Servicio implements Pagable, Serializable{

    private String descripcion;
    private double preciHora;
    private double horasTabajadas;


public Servicio(String descripcion, double preciHora, double horasTabajadas) {

    this.descripcion    = descripcion;
    this.preciHora      = preciHora;
    this.horasTabajadas = horasTabajadas;

}

public double calcularTotal(){
    return this.preciHora * this.horasTabajadas;

}

public double aplicarDescuento(double porcentaje){
     double total = this.calcularTotal();
     return total - (total * porcentaje / 100 );

}

public String descripcion(){
    return String.format("Servicio: %s | Precio/hora: $%.2f | Horas: %.1f | Total con Descuento: $%.2f", this.descripcion, this.preciHora, this.horasTabajadas, this.aplicarDescuento(10));

}

public String serializar(){
    return String.format("{tipo:'servicio', descripcion:'%s', precioHora:%.2f. horas:%.1f, total:%.2f}",
            descripcion, preciHora, horasTabajadas, calcularTotal());

}

public String getDescripcion(){
    return this.descripcion;
}

public double getPreciHora(){
    return this.preciHora;
}

public double getHorasTabajadas(){
    return this.horasTabajadas;
}

public String toString(){
    return this.descripcion;
}

}


