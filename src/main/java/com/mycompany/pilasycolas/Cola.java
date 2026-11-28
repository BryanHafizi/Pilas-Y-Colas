/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pilasycolas;

/**
 *
 * @author bryan
 */
public class Cola {
    // Atributos necesarios para la cola
    private nodo frente;
    private nodo fin;
    private int tamano;

    // Constructor de la cola
    public Cola() {
        frente = null;
        fin = null;
        tamano = 0;
    }

    // Método para verificar si la cola está vacía
    public boolean estaVacia() {
        return frente == null;
    }

    // Método para obtener el tamaño de la cola
    public int getTamano() {
        return tamano;
    }

    // Método Enqueue (insertar al final de la cola)
    public void enqueue(int dato) {
        nodo nuevo = new nodo(dato);
        if (estaVacia()) {
            frente = nuevo;
        } else {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo;
        tamano++;
    }

    // Método Dequeue (eliminar del frente de la cola)
    public int dequeue() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }
        int dato = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        tamano--;
        return dato;
    }

    // Método Peek (obtener el elemento del frente sin eliminarlo)
    public int peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return frente.getDato();
    }

    public String toString() {
        String res = "";
        nodo aux = frente;
        while (aux != null) {
            res += aux.getDato() + " -> ";
            aux = aux.getSiguiente();
        }
        res += "null";
        return res;
    }
}
