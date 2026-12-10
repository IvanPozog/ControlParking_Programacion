package parking.modelo;

import static parking.utilidades.Utilidades.validarMatricula;

public class Vehiculo {

    //Atributos
    private String matricula;
    private String propietario;
    private String descripcion;
    private boolean abonado;

    //Metodos
    //CONSTRUCTOR
    public Vehiculo(String matricula, String propietario, String descripcion, boolean abonado) {
        if (parking.utilidades.Utilidades.validarMatricula(matricula) == true) {
            this.matricula = matricula;
        }
        if (propietario.isEmpty()) {
            throw new IllegalArgumentException("Propietario vacio");

        } else {
            this.propietario = propietario;
        }
        if (descripcion.isEmpty()) {
            throw new IllegalArgumentException("Descripcion vacia");

        } else {
            this.descripcion = descripcion;
        }
        this.abonado = abonado;
    }

    //GETTERS
    public String getMatricula() {
        return matricula;
    }

    public String getPropietario() {
        return propietario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean getAbonado() {
        return abonado;
    }

    @Override
    public String toString() {
        return "Vehiculo: "
                + "Matricula= " + matricula
                + ", propietario= " + propietario
                + ", descripcion= " + descripcion
                + ", abonado= " + abonado;

    }
}
