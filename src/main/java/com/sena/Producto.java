package com.sena;

public class Producto {
    
    private String nombre;
    private double precio;
    private int cantidadStock;

    public Producto(String nombre, double precio, int cantidadStock){

        setNombre(nombre);
        setPrecio(precio);
        setPrecio(precio);
    }

    public String getNombre(){
        return nombre;
    }

    public double getPrecio(){
        return precio;
    }

    public int getCantidad(){
        return cantidadStock;
    }

    public void setNombre(String nombre){
         if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El producto debe de llevar un nombre");
        }
        this.nombre = nombre;
    }

    public void setPrecio(double precio){
        if(precio <= 0){
            throw new IllegalArgumentException("El precio tiene que ser mayor a 0");
        }
        this.precio = precio;
    }

    public void setCantidad(int cantidadStock){
        if(cantidadStock <= 0){
            throw new IllegalArgumentException("La cantidad del producot debe ser mayor que 0");
        }
        this.cantidadStock = cantidadStock;
    }

    public void ventas(int cantidad){
        if (cantidad <= 0){
            throw new IllegalArgumentException("No puede asignar una cantidad negativa a un producto");
        }

        if(cantidad > cantidadStock){
            throw new IllegalArgumentException("No hay esa cantidad de producto");
        }

        this.cantidadStock -= cantidad;
    }
}
