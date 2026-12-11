package parking.modelo;

import java.time.LocalDateTime;

public class Ticket {

    //CONSTANTES
    private final double P_MIN = 2;
    private final double P_MINUTO = 0.015;
    private final double P_DIA = 19;
    private final double P_SEMANA = 80;
    private final int LIMITE_MINUTOS = 90;
    private final int MINUTOS_DIA = 1440;
    private final int DIAS_SEMANA = 7;
    //Atributos
    
    private int numTicket = 1;
    private LocalDateTime fEntrada;
    private LocalDateTime fSalida;
    private String formaPago;
    private double totalPago;
    //VARIABLES
    private int nTotalEntradas;
    private int nTotalSalidas;
    private double totalFacturado;
    private int contEfectivo;
    private int contTarjeta;
    private int contMensual;

    //METODOS
}
