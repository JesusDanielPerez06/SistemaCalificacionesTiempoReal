/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.calificaciones;
import java.util.Scanner;
/**
 *
 * @author jesus
 */
public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ListaCalificaciones lista = new ListaCalificaciones();

        int opcion = 0;

        do {

            System.out.println("\n======================================");
            System.out.println("    SISTEMA DE CALIFICACIONES");
            System.out.println("======================================");
            System.out.println("1. Registrar calificacion");
            System.out.println("2. Mostrar calificaciones ordenadas");
            System.out.println("3. Consultar calificacion por posicion");
            System.out.println("4. Consultar calificacion minima");
            System.out.println("5. Consultar calificacion maxima");
            System.out.println("6. Consultar mediana");
            System.out.println("7. Corregir calificacion");
            System.out.println("8. Eliminar calificacion invalida");
            System.out.println("9. Buscar calificacion");
            System.out.println("10. Mostrar total de estudiantes");
            System.out.println("11. Mostrar calificaciones en orden inverso");
            System.out.println("12. Salir");
            System.out.println("======================================");
            System.out.print("Selecciona una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    // registramos una nueva calificacion
                    System.out.print("Ingresa la calificacion: ");
                    double nueva = teclado.nextDouble();

                    if (lista.insertarOrdenado(nueva)) {
                        System.out.println("calificacion registrada correctamente");
                    }
                    break;

                case 2:
                    // mostramos las calificaciones
                    lista.mostrarCalificaciones();
                    break;

                case 3:
                    // consultamos una posicion
                    System.out.print("Ingresa la posicion que deseas consultar: ");
                    int pos = teclado.nextInt();

                    double resultado = lista.consultarPosicion(pos);

                    if (resultado == -1) {
                        System.out.println("posicion no valida");
                    } else {
                        System.out.println("calificacion en la posicion " + pos + ": " + resultado);
                    }
                    break;

                case 4:
                    // consultamos la minima
                    if (lista.estaVacia()) {
                        System.out.println("no hay calificaciones registradas");
                    } else {
                        System.out.println("calificacion minima: " + lista.obtenerMinima());
                    }
                    break;

                case 5:
                    // consultamos la maxima
                    if (lista.estaVacia()) {
                        System.out.println("no hay calificaciones registradas");
                    } else {
                        System.out.println("calificacion maxima: " + lista.obtenerMaxima());
                    }
                    break;

                case 6:
                    // consultamos la mediana
                    if (lista.estaVacia()) {
                        System.out.println("no hay calificaciones registradas");
                    } else {
                        System.out.println("calificacion mediana: " + lista.obtenerMediana());
                    }
                    break;

                case 7:
                    // corregimos una calificacion
                    System.out.print("Ingresa la posicion de la calificacion a corregir: ");
                    int posicion = teclado.nextInt();

                    System.out.print("Ingresa la nueva calificacion: ");
                    double corregida = teclado.nextDouble();

                    if (lista.corregirCalificacion(posicion, corregida)) {
                        System.out.println("calificacion corregida correctamente");
                        lista.mostrarCalificaciones();
                    }
                    break;

                case 8:
                    // eliminamos una calificacion invalida
                    System.out.print("Ingresa la calificacion que deseas eliminar: ");
                    double eliminar = teclado.nextDouble();

                    if (lista.eliminarPorValor(eliminar)) {
                        System.out.println("calificacion eliminada correctamente");
                    } else {
                        System.out.println("no se encontro esa calificacion");
                    }
                    break;

                case 9:
                    // buscamos una calificacion
                    System.out.print("Ingresa la calificacion que deseas buscar: ");
                    double buscar = teclado.nextDouble();

                    if (lista.buscarCalificacion(buscar)) {
                        System.out.println("la calificacion si existe");
                    } else {
                        System.out.println("la calificacion no existe");
                    }
                    break;

                case 10:
                    // mostramos el total de estudiantes
                    System.out.println("total de estudiantes que entregaron: " + lista.getTamanio());
                    break;

                case 11:
                    // mostramos la lista en sentido contrario
                    lista.mostrarAtras();
                    break;

                case 12:
                    System.out.println("cerrando el sistema de calificaciones");
                    break;

                default:
                    System.out.println("opcion no valida");
            }

        } while (opcion != 12);

        teclado.close();
    }
}