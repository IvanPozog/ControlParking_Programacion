package parking.aplicacion;

import parking.modelo.Vehiculo;

public class AplicacionParking {

    public static void main(String[] args) {
//        Scanner teclado = new Scanner(System.in);
//        System.out.print("Dime la matricula: ");
//        String matricula = teclado.nextLine();
//        try {
//            Utilidades.validarMatricula(matricula);
//            System.out.println("Matricula valida");
//        }catch (IllegalArgumentException e) {
//            System.out.println(e.getMessage());
//        }
        try {
            Vehiculo v1 = new Vehiculo("1234ASD", "Ivan", "Mercedes rojo bajo", true);

            System.out.println(v1);
        } catch (IllegalArgumentException e) {
            System.out.println("Registro de vehiculo no valido");
        }

    }

}
