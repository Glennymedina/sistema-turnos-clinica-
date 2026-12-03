/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clinica;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/** Administra los turnos pendientes y las estadísticas de espera de la clínica. */
public class SistemaTurnos {
    private final PriorityQueue<Turno> espera = new PriorityQueue<>();
    private int proximoNumero = 1;
    private int atendidos;
    private long segundosAcumulados;

    /** Valida el nombre, asigna un número de turno y agrega al paciente a la cola. */
    public Turno registrar(String nombre, boolean preferencial, long segundo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Ingrese un nombre.");
        }

        Turno turno = new Turno(proximoNumero++, nombre.strip(), preferencial, segundo);
        espera.offer(turno);
        return turno;
    }

    /** Consulta el próximo turno sin retirarlo de la cola. */
    public Turno siguiente() {
        return espera.peek();
    }

    /** Retira el siguiente turno y suma los segundos que esperó desde su registro. */
    public Turno atender(long segundo) {
        Turno turno = espera.poll();

        if (turno != null) {
            segundosAcumulados += segundo - turno.getLlegada();
            atendidos++;
        }

        return turno;
    }

    /** Devuelve una copia ordenada por prioridad y número para mostrar la lista de espera. */
    public List<Turno> listaEspera() {
        List<Turno> copia = new ArrayList<>(espera);
        Collections.sort(copia);
        return copia;
    }

    /** Devuelve la cantidad de pacientes atendidos durante la sesión. */
    public int atendidos() {
        return atendidos;
    }

    /** Calcula la espera promedio en segundos. Devuelve cero si aún no hay atendidos. */
    public double promedioSegundos() {
        return atendidos == 0 ? 0 : (double) segundosAcumulados / atendidos;
    }
}