/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.calificaciones;

/**
 *
 * @author jesus
 */
public class ListaCalificaciones {
    private Nodo cabeza;
    private Nodo cola;
    private int tamanio;

    // iniciamos la lista vacia
    public ListaCalificaciones() {
        this.cabeza = null;
        this.cola = null;
        this.tamanio = 0;
    }

    // verificamos si la lista esta vacia
    public boolean estaVacia() {
        return cabeza == null;
    }

    // obtenemos el total de estudiantes
    public int getTamanio() {
        return tamanio;
    }

    // validamos que la calificacion este entre 0 y 100
    private boolean validarCalificacion(double calificacion) {
        return calificacion >= 0 && calificacion <= 100;
    }

    // insertamos una calificacion manteniendo el orden
    public boolean insertarOrdenado(double calificacion) {

        if (!validarCalificacion(calificacion)) {
            System.out.println("calificacion invalida, debe estar entre 0 y 100");
            return false;
        }

        Nodo nuevo = new Nodo(calificacion);

        // si la lista esta vacia
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } 
        // si la calificacion es menor o igual a la cabeza
        else if (calificacion <= cabeza.getCalificacion()) {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        } 
        // si la calificacion es mayor o igual a la cola
        else if (calificacion >= cola.getCalificacion()) {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        } 
        else {
            // buscamos donde insertar la calificacion
            Nodo actual = cabeza;

            while (actual != null && actual.getCalificacion() < calificacion) {
                actual = actual.getSiguiente();
            }

            Nodo ant = actual.getAnterior();

            nuevo.setAnterior(ant);
            nuevo.setSiguiente(actual);

            ant.setSiguiente(nuevo);
            actual.setAnterior(nuevo);
        }

        tamanio++;
        return true;
    }

    // mostramos todas las calificaciones de menor a mayor
    public void mostrarCalificaciones() {

        if (estaVacia()) {
            System.out.println("no hay calificaciones registradas");
            return;
        }

        System.out.println("\nCALIFICACIONES ORDENADAS");

        Nodo actual = cabeza;

        while (actual != null) {
            System.out.print(actual.getCalificacion());

            if (actual.getSiguiente() != null) {
                System.out.print(" <-> ");
            }

            actual = actual.getSiguiente();
        }

        System.out.println("\nTotal de estudiantes: " + tamanio);
    }

    // mostramos las calificaciones de mayor a menor
    public void mostrarAtras() {

        if (estaVacia()) {
            System.out.println("no hay calificaciones registradas");
            return;
        }

        System.out.println("\nCALIFICACIONES EN ORDEN INVERSO");

        Nodo actual = cola;

        while (actual != null) {
            System.out.print(actual.getCalificacion());

            if (actual.getAnterior() != null) {
                System.out.print(" <-> ");
            }

            actual = actual.getAnterior();
        }

        System.out.println();
    }

    // consultamos una calificacion por posicion
    public double consultarPosicion(int pos) {

        if (estaVacia() || pos < 1 || pos > tamanio) {
            return -1;
        }

        Nodo actual;

        // recorremos desde el extremo mas cercano
        if (pos <= tamanio / 2) {
            actual = cabeza;

            for (int i = 1; i < pos; i++) {
                actual = actual.getSiguiente();
            }
        } else {
            actual = cola;

            for (int i = tamanio; i > pos; i--) {
                actual = actual.getAnterior();
            }
        }

        return actual.getCalificacion();
    }

    // obtenemos la calificacion minima
    public double obtenerMinima() {

        if (estaVacia()) {
            return -1;
        }

        return cabeza.getCalificacion();
    }

    // obtenemos la calificacion maxima
    public double obtenerMaxima() {

        if (estaVacia()) {
            return -1;
        }

        return cola.getCalificacion();
    }

    // calculamos la mediana
    public double obtenerMediana() {

        if (estaVacia()) {
            return -1;
        }

        int mitad = tamanio / 2;

        Nodo actual = cabeza;

        // avanzamos hasta la posicion central
        for (int i = 0; i < mitad; i++) {
            actual = actual.getSiguiente();
        }

        // si el total es impar regresamos el valor central
        if (tamanio % 2 != 0) {
            return actual.getCalificacion();
        }

        // si es par promediamos los dos valores centrales
        return (actual.getCalificacion() + actual.getAnterior().getCalificacion()) / 2;
    }

    // corregimos una calificacion utilizando su posicion
    public boolean corregirCalificacion(int pos, double nuevaCalificacion) {

        if (pos < 1 || pos > tamanio) {
            System.out.println("posicion fuera de rango");
            return false;
        }

        if (!validarCalificacion(nuevaCalificacion)) {
            System.out.println("calificacion invalida");
            return false;
        }

        // eliminamos la calificacion anterior
        eliminarEnPosicion(pos);

        // insertamos la nueva calificacion manteniendo el orden
        insertarOrdenado(nuevaCalificacion);

        return true;
    }

    // eliminamos una calificacion por valor
    public boolean eliminarPorValor(double calificacion) {

        if (estaVacia()) {
            return false;
        }

        Nodo actual = cabeza;

        // buscamos la calificacion
        while (actual != null && actual.getCalificacion() != calificacion) {
            actual = actual.getSiguiente();
        }

        if (actual == null) {
            return false;
        }

        // si solamente existe un nodo
        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } 
        // si eliminamos la cabeza
        else if (actual == cabeza) {
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);
        } 
        // si eliminamos la cola
        else if (actual == cola) {
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        } 
        else {
            // conectamos los nodos vecinos
            actual.getAnterior().setSiguiente(actual.getSiguiente());
            actual.getSiguiente().setAnterior(actual.getAnterior());
        }

        actual.setAnterior(null);
        actual.setSiguiente(null);

        tamanio--;

        return true;
    }

    // eliminamos una calificacion por posicion
    public boolean eliminarEnPosicion(int pos) {

        if (estaVacia() || pos < 1 || pos > tamanio) {
            System.out.println("posicion fuera de rango");
            return false;
        }

        Nodo actual = cabeza;

        // buscamos la posicion indicada
        for (int i = 1; i < pos; i++) {
            actual = actual.getSiguiente();
        }

        // si es el unico nodo
        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } 
        // si es la cabeza
        else if (actual == cabeza) {
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);
        } 
        // si es la cola
        else if (actual == cola) {
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        } 
        else {
            actual.getAnterior().setSiguiente(actual.getSiguiente());
            actual.getSiguiente().setAnterior(actual.getAnterior());
        }

        actual.setAnterior(null);
        actual.setSiguiente(null);

        tamanio--;

        return true;
    }

    // buscamos si existe una calificacion especifica
    public boolean buscarCalificacion(double calificacion) {

        Nodo actual = cabeza;

        while (actual != null) {

            if (actual.getCalificacion() == calificacion) {
                return true;
            }

            actual = actual.getSiguiente();
        }

        return false;
    }
}

