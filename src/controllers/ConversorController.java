package controllers;

//Swing, cuando mostrás algo en un JLabel, necesita texto (String), no números.
import service.CallApi;


public class ConversorController {

    private CallApi api = new CallApi();

    public double convertir(String from, String to, double value) {
        double rate = api.obtenerConversion(from, to);
        System.out.println("Valor de la mondeda: " + rate);
        return value * rate;
    }



}
