/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clinica;

/** Guarda los datos del paciente y define qué turno pasa primero. */
public class Turno implements Comparable<Turno> {
    private final int numero;
    private final String nombre;
    private final boolean preferencial;
    private final long llegada;

    public Turno(int numero, String nombre, boolean preferencial, long llegada) {
        this.numero = numero;
        this.nombre = nombre;
        this.preferencial = preferencial;
        this.llegada = llegada;
    }

    public long getLlegada() {
        return llegada;
    }

    @Override
    public int compareTo(Turno otro) {
        if (preferencial != otro.preferencial) {
            if (preferencial) return -1;
            return 1;
        }
        return Integer.compare(numero, otro.numero);
    }

    @Override
    public String toString() {
        String tipo = preferencial ? "Preferencial" : "Normal";
        return String.format("T%03d  %-15s  %s", numero, nombre, tipo);
    }
}