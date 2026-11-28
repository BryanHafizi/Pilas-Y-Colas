/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pilasycolas;

/**
 *
 * @author bryan
 */
public class nodo {
    // REUTILICE EL CODIGO DEL NODO DE LAS LISTAS ENLAZADAS :v
     // atriburos del nodo
    private int dato;
    private nodo siguiente;

    // constructores del nodo

    // insertar al funal de la lista
    public nodo(int x) {
        dato = x;
        siguiente = null;
    }

    // insertar al inicio de la lista
    public nodo(int x, nodo sig) {
        dato = x;
        siguiente = sig;
    }

    // metodos de acceso

    public void setDato(int x) {
        dato = x;
    }

    public int getDato() {
        return dato;
    }

    public nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(nodo sig) {
        siguiente = sig;
    }
    
}
