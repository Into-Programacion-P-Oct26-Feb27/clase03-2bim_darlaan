/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo062 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creación de arreglo bidimensionales
        
        int[][] arreglo1 = {{10, 41, 40}, {1, 2, 3}};
        /*
        10      41      40
        1       2       3
        */
        int suma = 0;
        int valor;
        int sumaIndices = 0;
        for (int fila = 0; fila < arreglo1.length; fila++) {
            for (int col = 0; col < arreglo1[fila].length; col++) {
                valor = arreglo1[fila][col];
                sumaIndices = fila + col;
                
                if (sumaIndices % 2 == 0 && sumaIndices > 0){
                    /*
                    en la linea 32 la condicion me esta diciendo que la suma de indices
                    que me den numero par y la suma de indices mayor a 
                    0 deben sumarse, en el arreglo los unicos valores asi son 40 y 2 en la posicion
                    [0][2] y la posicion [1][1]
                    */
                    suma = suma + valor;
                }
                
            }
        }
        System.out.printf("Suma de valores del arreglo: %d\n", suma);
    }
    
}
