/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clinica;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/** Presenta el menú de recepción y valida los datos ingresados por teclado. */
public class Principal {
    private static long segundoActual() {
        return System.nanoTime() / 1_000_000_000L;
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--demo")) {
            Demostracion.main(args);
            return;
        }

        SistemaTurnos sistema = new SistemaTurnos();
        Scanner entrada = new Scanner(System.in);

        System.out.println("RECEPCIÓN DE LA CLÍNICA");

        while (true) {
            System.out.println("\n1 Registrar   2 Ver siguiente   3 Atender");
            System.out.println("4 Lista de espera   5 Promedio   0 Salir");
            System.out.print("Opción: ");

            if (!entrada.hasNextLine()) return;

            switch (entrada.nextLine().strip()) {
                case "1":
                    registrar(entrada, sistema);
                    break;
                case "2":
                    mostrar("Siguiente", sistema.siguiente());
                    break;
                case "3":
                    mostrar("Atendido", sistema.atender(segundoActual()));
                    break;
                case "4":
                    listar(sistema);
                    break;
                case "5":
                    estadistica(sistema);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Elija una opción del menú.");
            }
        }
    }

    private static void registrar(Scanner entrada, SistemaTurnos sistema) {
        System.out.print("Nombre del paciente: ");
        if (!entrada.hasNextLine()) return;

        String nombre = entrada.nextLine();

        if (nombre.isBlank()) {
            System.out.println("Ingrese un nombre.");
            return;
        }

        System.out.print("Tipo (1 normal, 2 preferencial): ");
        if (!entrada.hasNextLine()) return;

        String tipo = entrada.nextLine().strip();

        if (!tipo.equals("1") && !tipo.equals("2")) {
            System.out.println("Tipo inválido. Registro cancelado.");
            return;
        }

        mostrar("Registrado", sistema.registrar(nombre, tipo.equals("2"), segundoActual()));
    }

    static void mostrar(String accion, Turno turno) {
        System.out.println(turno == null ? "Lista de espera vacía." : accion + ": " + turno);
    }

    static void listar(SistemaTurnos sistema) {
        List<Turno> lista = sistema.listaEspera();
        System.out.println("Pendientes: " + lista.size());

        if (lista.isEmpty()) System.out.println("Lista de espera vacía.");

        for (Turno turno : lista) {
            System.out.println(turno);
        }
    }

    static void estadistica(SistemaTurnos sistema) {
        if (sistema.atendidos() == 0) {
            System.out.println("Aún no hay pacientes atendidos.");
            return;
        }

        System.out.printf(
                Locale.forLanguageTag("es-PE"),
                "Atendidos: %d   Promedio: %.1f s%n",
                sistema.atendidos(),
                sistema.promedioSegundos()
        );
    }
}
