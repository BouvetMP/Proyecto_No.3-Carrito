package com.sena;

import java.util.ArrayList;

public class Carrito {
    
    private ArrayList<Producto> items = new ArrayList<>();

    public void agregar(Producto producto){
        items.add(producto);
    }

    public void listar(){
        for (Producto producto: items){
            System.out.println("Productos: " + producto.getNombre() + " - Precio: " + producto.getPrecio());
        }
    }

    public double total(){
        double suma = 0;
        for (Producto producto: items){
            suma += producto.getPrecio();
        }
        return suma;
    }

    public void mostrarCarrito(){
        System.out.println("\n---------------------------------");
        System.out.println("Los Productos elegidos son: ");
        listar();
        System.out.println("El Total a pagar es: " + (int) total());
    }
}