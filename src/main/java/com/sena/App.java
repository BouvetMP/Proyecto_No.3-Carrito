package com.sena;

public class App {
    public static void main(String[] args) {

        Producto producto1 = new Producto("Tomates", 700, 10);
        Producto producto2 = new Producto("Arroz", 2500, 15);
        Producto producto3 = new Producto("Lentejas", 2000, 5);
        Producto producto4 = new Producto("Frijoles", 2900, 12);
        Producto producto5 = new Producto("Aceite", 13500, 3);
        Producto producto6 = new Producto("Atún", 5000, 7);
        Producto producto7 = new Producto("Galletas", 8000, 5);
        Producto producto8 = new Producto("Salsa de tomate", 2800, 6);

        Carrito carrito1 = new Carrito();
        carrito1.agregar(producto2);
        carrito1.agregar(producto3);
        carrito1.agregar(producto5);
        carrito1.agregar(producto6);

        Carrito carrito2 = new Carrito();
        carrito2.agregar(producto8);
        carrito2.agregar(producto7);
        carrito2.agregar(producto4);
        carrito2.agregar(producto1);
        carrito2.agregar(producto3);

        carrito1.mostrarCarrito();
        carrito2.mostrarCarrito();
    }
}