package parking.utilidades;


import java.time.format.DateTimeFormatter;


public class Utilidades {

    public static boolean validarMatricula(String matricula) {
        int caracteres = matricula.length();
        boolean valido = true;
        if (caracteres != 7) {
            valido = false;
            throw new IllegalArgumentException("Matricula no valida");
            
        }

        for (int i = 0; i < 4; i++) {
            char caracter = matricula.charAt(i);
            if (!Character.isDigit(caracter)) {
                valido = false;
                throw new IllegalArgumentException("Matricula no valida");
            }

        }
        for (int i = 4; i < 7; i++) {
            char caracter = matricula.charAt(i);
            if (!Character.isUpperCase(caracter)) {
                valido = false;
                throw new IllegalArgumentException("Matricula no valida");
            }
        }
        return valido;
    }
    
    public static void leerFechaHora(String mensaje){
     
    }
}
