/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clinica;

/** Reproduce un caso de cuatro pacientes con tiempos fijos para verificar el resultado. */
public class Demostracion {
    public static void main(String[] args) {
        long segundo;
        SistemaTurnos sistema = new SistemaTurnos();

        String[] nombres = {"Ana", "Luis", "Rosa", "Iván"};
        boolean[] preferencia = {false, true, true, false};

        System.out.println("REGISTRO");

        for (int i = 0; i < nombres.length; i++) {
            segundo = i * 30L;
            System.out.printf("%3d s   %s%n",
                    segundo, sistema.registrar(nombres[i], preferencia[i], segundo));
        }

        System.out.println("\nCONSULTA");
        Principal.mostrar("Siguiente", sistema.siguiente());
        Principal.listar(sistema);

        System.out.println("\nATENCIÓN");

        for (int i = 0; i < nombres.length; i++) {
            segundo = 120L + i * 30L;
            Turno turno = sistema.atender(segundo);

            System.out.printf("%d s   %s   espera %d s%n",
                    segundo, turno, segundo - turno.getLlegada());
        }

        System.out.println("\nCIERRE");
        Principal.listar(sistema);
        Principal.estadistica(sistema);
    }
}
