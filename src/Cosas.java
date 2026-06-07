public class Cosas {
    public static void main(String[] args) {
        System.out.println("Pruena de print");

        ///NOMBRES
        String nombre = "Juan";
        
        while (true) {
            if (nombre.equals("Juan")) {
                System.out.println("El nombre es Juan");
                break;
            } else {
                System.out.println("El nombre no es Juan");
            }if (nombre.equals("Juan")) {
                System.out.println("El nombre es Pedro");
            } else {
                System.out.println("El nombre no es Pedro");
            }
        }

        for (int i=0; i<5; i++) {
            if (i==3){
                continue;
            }
            System.out.println("El valor de i es: " + i);
        }




    }

        

    


}
