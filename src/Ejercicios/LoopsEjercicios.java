package Ejercicios;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
public class LoopsEjercicios {
    public static void main(String[] args) {

        // 1. Imprime los números del 1 al 10 usando while.
            int i = 0;
            while (i<10) {
                ++i;
                System.out.println(i);
            }
        // 2. Usa do-while para mostrar todos los valores de un ArrayList.
            int arr= 0;
            ArrayList<Integer> lista = new ArrayList<>();

            do {
                ++arr;
                lista.add(arr);
            } while (arr < 3);

            System.out.println(lista);
        // 3. Imprime los múltiplos de 5 del 1 al 50 usando for.
            for(int n=1;n <= 50;++n){
                if (n%5==0){
                    System.out.println("Es multipo de 5: "+n);
                }
                
            }
        // 4. Recorre un Array de 5 números e imprime la suma total.
            int[] numeros=  {10, 20, 30, 40, 50};
            int total=0;
            for (int e = 0; e < numeros.length; e++) {
                total+=numeros[e];
                
            } 
            System.out.println(total);
        // 5. Usa un for para recorrer un Array y mostrar sus valores.
            int[] numeros3=  {10, 20, 30, 40, 50};
            
            for (int r = 0; r < numeros3.length; r++) {
                
                System.out.println(numeros3[r]);
            } 
            
        // 6. Usa for-each para recorrer un HashSet y un HashMap.
            
            HashSet<String> conjunto = new HashSet<>();
            conjunto.add("hola");
            conjunto.add("Adios");
            conjunto.add("hola");

            HashMap<String, Integer>mapa =new HashMap<>();
            mapa.put("edad", 25);
            mapa.put("altura", 180);
            for(String Saludo: conjunto){
                System.out.println(Saludo);
            }

            for (Map.Entry<String, Integer> entry : mapa.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        // 7. Imprime los números del 10 al 1 (descendiente) con un bucle for.
            for(int d=10; d >0;--d){
                System.out.println(d);
            }
        // 8. Usa continue para saltar los múltiplos de 3 del 1 al 20.
            for(int M=0;M<=20;++M){
                if (M%3==0) {
                    continue;
                } System.out.println(M);
            }
        // 9. Usa break para detener un bucle cuando encuentres un número negativo en un array.
            int [] negativo={4,4,5,-6,8};
            for(int Negativos : negativo){
                if (Negativos > 0){
                    System.out.println(Negativos);
                }else{
                    break;
                }
            }
        // 10. Crea un programa que calcule el factorial de un número dado.
            int resultado= 1;
            for(int r= 1;r<=5; ++r){
                resultado = resultado * r;
                
            }System.out.println(resultado);

    }
}
