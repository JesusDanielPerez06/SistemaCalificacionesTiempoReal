/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.calificaciones;

/**
 *
 * @author jesus
 */
public class Nodo {
    private double calificacion;
    private Nodo anterior;
    private Nodo siguiente;

    // guardamos la calificacion y ponemos los enlaces en null
    public Nodo(double calificacion) {
        this.calificacion = calificacion;
        this.anterior = null;
        this.siguiente = null;
    }

    // obtenemos la calificacion
    public double getCalificacion() {
        return calificacion;
    }

    // modificamos la calificacion
    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    // obtenemos el nodo anterior
    public Nodo getAnterior() {
        return anterior;
    }

    // asignamos el nodo anterior
    public void setAnterior(Nodo anterior) {
        this.anterior = anterior;
    }

    // obtenemos el nodo siguiente
    public Nodo getSiguiente() {
        return siguiente;
    }

    // asignamos el nodo siguiente
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}

