# Reserva de Asientos en Avión

**Autor:** Miguel David Portillo Padilla

## Descripción

Programa en Java que permite gestionar la reserva de asientos en un avión mediante consola.  
El sistema solicita al usuario el número de filas y columnas para definir la disposición de los asientos, permitiendo trabajar con diferentes configuraciones como 2x2, 5x3, 50x40, entre otras.

Los asientos se representan visualmente en forma de matriz, donde cada posición indica si el asiento está disponible u ocupado.

## Funcionalidades

1. **Ver estado de los asientos:**  
   Muestra la disposición actual de los asientos en el avión.  
   Cada asiento disponible se representa con **"[O]"**, mientras que los asientos vendidos se muestran con **"[X]"**.

   Ejemplo para un avión de 3 filas por 3 columnas:

   ```
   [O][X][O]
   [O][O][X]
   [X][X][O]
   ```

2. **Vender asiento:**  
   Permite vender un asiento ingresando el número de fila y columna.  
   Solo se podrá vender si:

    - El asiento está disponible ("O").
    - La posición ingresada existe dentro de los límites definidos.

   Al venderse, el asiento pasa a marcarse como **"X"**.

3. **Cantidad de asientos disponibles y ocupados:**  
   Muestra el total de asientos:

    - Disponibles (O)
    - Ocupados (X)

4. **Salir:**  
   Permite finalizar la ejecución del programa.

## Instrucciones de uso

1. Iniciar el programa.
2. Ingresar el número de filas y columnas del avión.
3. Utilizar el menú para seleccionar una opción:

    - **Ver Asientos:** Visualiza la disposición actual.
    - **Vender Asiento:** Ingresa fila y columna del asiento a reservar.
    - **Imprimir Número de Asientos Disponibles y Ocupados:** Consulta el estado general.
    - **Salir:** Finaliza el programa.

4. Repetir las operaciones necesarias hasta seleccionar **“Salir”**.
