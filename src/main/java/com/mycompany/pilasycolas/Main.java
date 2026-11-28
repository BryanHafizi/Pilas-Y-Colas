/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pilasycolas;

/**
 *
 * @author bryan
 */
public class Main {
    public static void main(String[] args) {
        //PRUEBA - PILAS
        Pila pila = new Pila();

        // 1. Verificar si está vacía al inicio
        System.out.println("¿La pila está vacía? " + pila.isEmpty());

        // 2. Insertar elementos (push)
        System.out.println("\nInsertando 10, 20 y 30...");
        pila.push(10);
        pila.push(20);
        pila.push(30);

        // 3. Mostrar estado de la pila
        System.out.println("Contenido de la pila: " + pila.toString());
        System.out.println("Tamaño actual: " + pila.size());
        System.out.println("Elemento en el tope (peek): " + pila.peek());

        // 4. Eliminar elementos (pop)
        System.out.println("\nSacando el tope (pop): " + pila.pop());
        System.out.println("Pila después del pop: " + pila.toString());
        System.out.println("Nuevo tope (peek): " + pila.peek());
        System.out.println("Tamaño actual: " + pila.size());

        // 5. Vaciar la pila por completo
        System.out.println("\nVaciando el resto de la pila...");
        System.out.println("Pop: " + pila.pop());
        System.out.println("Pop: " + pila.pop());
        System.out.println("¿La pila está vacía? " + pila.isEmpty());
        
        System.out.println("================================================================");
        System.out.println("================================================================");
        //PRUEBA - COLAS (q raro sono eso)
        Cola cola = new Cola();

        // 1. Verificar si está vacía al inicio
        System.out.println("¿La cola está vacía? " + cola.estaVacia());

        // 2. Insertar elementos (enqueue)
        System.out.println("\nEncolando 10, 20 y 30...");
        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);

        // 3. Mostrar estado de la cola
        System.out.println("Contenido de la cola: " + cola.toString());
        System.out.println("Tamaño actual: " + cola.getTamano());
        System.out.println("Elemento al frente (peek): " + cola.peek());

        // 4. Eliminar elementos (dequeue)
        System.out.println("\nAtendiendo el frente (dequeue): " + cola.dequeue());
        System.out.println("Cola después del dequeue: " + cola.toString());
        System.out.println("Nuevo frente (peek): " + cola.peek());
        System.out.println("Tamaño actual: " + cola.getTamano());

        // 5. Vaciar la cola por completo
        System.out.println("\nVaciando el resto de la cola...");
        System.out.println("Dequeue: " + cola.dequeue());
        System.out.println("Dequeue: " + cola.dequeue());
        System.out.println("¿La cola está vacía? " + cola.estaVacia());
    }
}
