/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pilasycolas;

/**
 *
 * @author bryan
 */
public class Pila {
    private nodo tope;
    private int tamano;

    // Constructor de la lista ligada
    public Pila() {
        tamano = 0;
        tope = null;
    }
    // Método para verificar si la lista está vacía
    public boolean isEmpty() {
        return tope == null;
    }

    // Método para obtener el tamaño de la lista
    public int size() {
        return tamano;
    }
    // Método Push (insertar al inicio)
    public void push(int dato) {
        nodo nuevo = new nodo(dato, tope);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamano++;
    }
    // Metodo Pop (eliminar al inicio)
    public int pop (){
        if (isEmpty()) {
            throw new IllegalStateException("La lista está vacía");
        }
        int dato = tope.getDato();
        tope = tope.getSiguiente();
        tamano--;
        return dato;
    }
    // Metodo Peek (obtener el tope de la pila)
    public int peek(){
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.getDato();
    }
    // Metodo toString
    public String toString() {
        String res = "";
        nodo aux = tope;
        while (aux != null) {
            res += aux.getDato() + " -> ";
            aux = aux.getSiguiente();
        }
        res += "null";
        return res;
    }
}
