package com.miguecode.reservaaerolinea;

import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.function.Function;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    /*
    Crear un programa que permita gestionar la reserva de asientos en un avión. El programa debe solicitar al
    usuario el número de filas y columnas del avión para determinar la disposición de los asientos. (Es decir que
    dicho código debe poder procesar diferentes configuraciones de asientos, ej: 2x2, 5x3, 50x40, etc..)
    Funcionalidades:
    mediante un menú por consola se tendrá que ofrecer 4 opciones:
    1. Esta opción mostrará el estado actual de los asientos en el avión. Cada asiento disponible se
    representará con "[O]", mientras que los asientos vendidos tendrán una "[X]". Por ejemplo, para un
    avión de 3 filas por 3 columnas con dos asientos vendidos, la visualización podría ser la siguiente:
    [O][X][O]
    [O][O][X]
    [X][X][O]
    2. El usuario podrá vender un asiento ingresando el número de fila y columna del asiento deseado. Sin
    embargo, solo se podrá vender un asiento si está disponible (marcado como "O") y si el asiento
    solicitado existe dentro de los límites especificados para filas y columnas. Para marcar un asiento como
    ocupado se utilizará el símbolo “X”
    3. Esta opción mostrará la cantidad de asientos disponibles (marcados como "O") y la cantidad de
    asientos ocupados (marcados como "X") en el avión.
    4. Salir: Permite salir del programa.
    Instrucciones para el Usuario:
    • Inicie el programa y proporcione el número de filas y columnas del avión.
    • Utilice el menú para seleccionar una de las opciones disponibles.
    • Si selecciona "Ver Asientos", verá la disposición actual de los asientos.
    • Si selecciona "Vender Asiento", ingrese la fila y columna del asiento a vender.
    • Si selecciona "Imprimir Número de Asientos Disponibles y Ocupados", obtendrá esta información.
    • Si desea salir del programa, seleccione "Salir".
     */
    static void main(String[] args) {
        short filas, columnas, op = 0;
        boolean[][] asientos;
        System.out.println("---- Bienvenido a la Areolinea World Flight Solution WFS ----");
        System.out.println("Ingrese la cantidad de filas y columnas de asientos a vender siguiendo el ejemplo a continuación: ");
        System.out.println("Filas: 3, Columnas: 4\n");
        System.out.printf("\t%-5s %-5s %-5s %-5s\n", "C1", "C2", "C3", "C4");
        System.out.printf("F1\t%-5s %-5s %-5s %-5s\n", "[O]", "[X]", "[O]", "[O]");
        System.out.printf("F2\t%-5s %-5s %-5s %-5s\n", "[O]", "[O]", "[X]", "[O]");
        System.out.printf("F3\t%-5s %-5s %-5s %-5s\n", "[O]", "[O]", "[O]", "[O]");
        System.out.println("\nO: Asiento disponible\nX: Asiento ocupado");
        filas = leerDato("\nIngrese numero de filas: ", Short::parseShort);
        columnas = leerDato("Ingrese numero de columnas: ", Short::parseShort);
        if (filas < 1 || columnas < 1) {
            System.out.println("---- Debe ingresar un valor valido superior a 0 para filas y columnas ----");
            return;
        }
        asientos = new boolean[filas][columnas];
        System.out.println();
        do {
            imprimirMenu();
            op = leerDato("Seleccione una opción: ", Short::parseShort);
            redireccionarOpcion(op, asientos);
        } while (op != 4);
    }

    static void imprimirMenu () {
        System.out.println("---- Ingrese la operacion a realizar ----");
        System.out.println("1. Ver Asientos");
        System.out.println("2. Vender Asiento");
        System.out.println("3. Imprimir Resumen de Asientos");
        System.out.println("4. Salir");
    }

    static void redireccionarOpcion(short opcion, boolean[][] asientos) {
        switch (opcion) {
            case 1:
                verAsientos(asientos);
                break;
            case 2:
                venderAsiento(asientos);
                break;
            case 3:
                resumen(asientos);
                break;
            default:
                System.out.println("---- Ingresa una opcion correcta ----\n");
        }
    }

    static void verAsientos (boolean[][] asientos) {
        System.out.print("\t");
        for(int j=0; j<asientos[0].length; j++) {
            System.out.printf("%-5s", "C"+(j+1));
        }
        for(int i=0; i<asientos.length; i++) {
            System.out.printf("\nF%d\t", (i+1));
            for(int j=0; j<asientos[i].length; j++) {
                System.out.printf("%-5s", "["+(asientos[i][j]?"x":"O")+"]");
            }
        }
        System.out.println("\n\nO: Asiento disponible\nX: Asiento ocupado");
        System.out.println();
    }

    static void venderAsiento(boolean[][]asientos) {
        verAsientos(asientos);
        short fila = leerDato("Ingrese el valor de la fila: ", Short::parseShort);
        short columna = leerDato("Ingrese el valor de la columna: ", Short::parseShort);
        if (fila < 1 || columna < 1 || fila > asientos.length || columna > asientos[0].length) {
            System.out.println("---- Debe ingresar un valor valido para filas y columnas ----\n");
            return;
        }

        if (asientos[fila-1][columna-1]) {
            System.out.println("---- Asiento ya se encuentra ocupado ----\n");
            return;
        }

        asientos[fila-1][columna-1] = true;
        System.out.println("---- Asiento vendido de correctamente ----\n");
    }

    static void resumen(boolean[][] asientos) {
        short asientosDisponibles = 0, asientosOcupados = 0;
        for (boolean[] filaAsiento : asientos) {
            for (boolean b : filaAsiento) {
                if (b) asientosOcupados++;
                else asientosDisponibles++;
            }
        }

        System.out.printf("\nAsientos disponibles: %s\nAsientos ocupados: %s\n\n", asientosDisponibles, asientosOcupados);
    }

    static <T> T leerDato(String mensaje, Function<String, T> parser) {
        Scanner entrada  = new Scanner(System.in);
        T valor = null;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print(mensaje);
                valor = parser.apply(entrada.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("---- Valor incorrecto, intenta de nuevo ----");
            }
        }
        return valor;
    }
}
