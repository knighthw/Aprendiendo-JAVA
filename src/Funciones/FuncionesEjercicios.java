package Funciones;


import java.util.ArrayList;
import java.util.Arrays;

import javax.management.monitor.MonitorSettingException;



public class FuncionesEjercicios {
    public static void main(String[] args) {    

        // 1. Crea una función que imprima "¡Te doy la bienvenida al curso de Java desde cero!".
                Saludo();
        // 2. Escribe una función que reciba un nombre como parámetro y salude a esa persona.
                Saludo2("Marcos");
        // 3. Haz un método que reciba dos números enteros y devuelva su resta.
                RestarDosNumeros(2,3);
        // 4. Crea un método que calcule el cuadrado de un número (n * n).
                CuadradoNumero(2);
        // 5. Escribe una función que reciba un número y diga si es par o impar.
                ParImpar(2);
        // 6. Crea un método que reciba una edad y retorne true si es mayor de edad (y false en caso contrario).
                var state= Edad(18);
                System.out.println(state);
        // 7. Implementa una función que reciba una cadena y retorne su longitud.
                
                
                System.out.println(Cadena("BUENASTARDES"));
        //  8. Crea un método que reciba un array de enteros, calcula su media y lo retorna.
            var numeros = new ArrayList<>(Arrays.asList(1,2,3 ));
            System.out.println(Media(numeros));
        // 9. Escribe un método que reciba un número y retorna su factorial.
                
                System.out.println(Factorial(5));
        // 10. Crea una función que reciba un ArrayList<String> y lo recorra mostrando cada elemento.
            var recorrer = new ArrayList<>(Arrays.asList("manzana", "pera", "pomelo", "mango" ));
            Mostrar(recorrer);
    
    }

    // Ex 01
    public static void Saludo(){
        System.out.println("¡Te doy la bienvenida al curso de Java desde cero!");

    }

    // Ex 02
    public static void Saludo2(String name){
        System.out.println("Hola como estas? "+ name);

    }
    // Ex 03
    public static void RestarDosNumeros(int numero1, int numero2){
        int resta = numero1 - numero2;
        System.out.println("El resultado de la resta es "+ resta);

    }
    // Ex 04
    public static void CuadradoNumero(int numero){
        int Cuadrado = numero * numero;
        System.out.println("El Cuadrado es: "+ Cuadrado);

    }
    //Ex 05
    public static void ParImpar(int numero){
        if (numero % 2 == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("Es impar");
        }

    }

    //Ex 06 Crea un método que reciba una edad y retorne true si es mayor de edad (y false en caso contrario).
    public static boolean Edad(int edad){
        if(edad >= 18){
            return true;
        }else{
            return false;
        }
    }
    // Ex 07
    public static int Cadena(String cadena){
        int valor=cadena.length();
        return valor;
    }
    //Ex 08
    public static int Media(ArrayList<Integer> media){
        int suma=0;
        for(int numero: media){
             suma =suma + numero;
            
        } return suma / media.size();
        
    }

    //Ex 09
    public static int Factorial(Integer factorial){

        int resultado= 1;
        for(int r= 1;r<= factorial; ++r){
            resultado = resultado * r;
                
        }return resultado;
        
    }
    //Ex 10
    public static void Mostrar(ArrayList<String> mostrar){
        for(String fruta: mostrar){
            System.out.println(fruta);

        }
    }

    // VOID - no retorna nada, solo imprime. No puedes usar el resultado en otro lado.
    public static void Saludar(String nombre){
        System.out.println("Hola " + nombre);
    }

    // CON RETORNO - retorna un int, puedes usar el resultado: guardarlo, imprimirlo, operarlo.
    public static int Sumar(int a, int b){
        return a + b;
    }

}
