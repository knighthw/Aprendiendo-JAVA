package Funciones;

import java.util.ArrayList;
import java.util.Arrays;

public class Funciones {
    public static void main(String[] args) {
        for(int i=0;i < 5; i++){
            sendEmail();
        }

        sendEmailToUser("Sebas");
        sendEmailToUser("Marcos", "marcos@gmail.com");

        var users = new ArrayList<>(Arrays.asList("brais@gmail.com", "moure@gmail.com"));
        sendEmailToUser(users);

        var state=sendEmailWithState("Sebas@gmail.com");
        System.out.println(state);

        System.out.println(sendEmailWithState(""));
    }

    public static void sendEmail(){
        System.out.println("Enviar Email");
    }

    public static void sendEmailToUser(String name){
        System.out.println("Enviar Email a "+ name);
    }


    //Funcion con 2 parametros
    public static void sendEmailToUser(String name, String Email){
        System.out.println("Enviar Email a "+ name +" "+Email);
    }




    public static void sendEmailToUser(ArrayList<String> emails) {
        for (String email: emails) {
            sendEmailToUser(email);
        }
    }


    //FUncion con retorno
    public static boolean sendEmailWithState(String email){
        if (email.isEmpty()){
            return false;
        }
        System.out.println("Se envia Email a "+ email);

        return true;
    }

}
