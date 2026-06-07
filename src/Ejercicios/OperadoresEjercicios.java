package Ejercicios;

public class OperadoresEjercicios {
        public static void main(String[] args) {

        // 1. Crea una variable con el resultado de cada operación aritmética.
        int a= 3;
        int b=2;
        int suma = a + b;
        int resta = a - b;
        int multiplicacion = a * b;
        int division= a / b;
        int modulo = a % b; 
        System.out.println("La suma es= "+ suma);
        System.out.println("La resta es= "+ resta);
        System.out.println("La multiplicacion es= "+ multiplicacion);
        System.out.println("La division es= "+ division);
        System.out.println("El modulo es= "+ modulo);

        // 2. Crea una variable para cada tipo de operación de asignación.
        int d = 1;
        d+= a;
        System.out.println("Ahora d con suma vale: "+ d);
        d-= a;
        System.out.println("Ahora d con resta vale: "+ d);
        d*= a;
        System.out.println("Ahora d con multiplicacion vale: "+ d);
        d/= a;
        System.out.println("Ahora d con division vale: "+ d);
        d%= a;
       System.out.println("Ahora d con modulo vale: "+ d);


        // 3. Imprime 3 comparaciones verdaderas con diferentes operadores de comparación.
            
        int numero= 3;
        int numero2=3;
        
        System.out.println(numero==numero2);
        System.out.println(numero==3);
        System.out.println(numero>=numero2);
        
        // 4. Imprime 3 comparaciones falsas con diferentes operadores de comparación.
        
            System.out.println(numero!=numero2);
            System.out.println(numero<numero2);
            System.out.println(numero>numero2);
        // 5. Utiliza el operador lógico and.
            System.out.println(true&&true);
        // 6. Utiliza el operador lógico or.
            System.out.println((numero==2)|(numero2==3));
        // 7. Combina ambos operadores lógicos.
            System.out.println((numero==2)&&(numero2==2)|(numero2==3));
        // 8. Añade alguna negación.
            System.out.println(a!=b);
        // 9. Imprime 3 ejemplos de uso de operadores unarios.
            System.out.println(++numero);
            System.out.println(+numero);
            System.out.println(--numero);
        // 10. Combina operadores aritméticos, de comparación y lógicos.
            int subir = 2;
            int bajar=1;
            System.out.println("Tiene que subir "+subir+"pisos y bajar "+bajar+"pisos");
            System.out.println("Al final realmente es necesario subir solo "+(subir - bajar)+"pisos");
            System.out.println("Solo subiran 2 pisos?"+ ((subir-bajar==1)||(bajar==1)));
    }
}
