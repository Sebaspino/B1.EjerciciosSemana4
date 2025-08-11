package com.example;

public class parqueadero {

    // ATRIBUTOS
    private int capacidad;
    private boolean conVigilante;
    private String localizacion;
    private boolean iluminacion;
    private boolean senalizacion;
    private boolean conPago;

    // CONSTRUCTOR
    public parqueadero(int capacidad, boolean conVigilante, String localizacion, boolean iluminacion,
            boolean senalizacion, boolean conPago) {
        this.capacidad = capacidad;
        this.conVigilante = conVigilante;
        this.localizacion = localizacion;
        this.iluminacion = iluminacion;
        this.senalizacion = senalizacion;
        this.conPago = conPago;
    }

    // GETTER - SETTER
    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public boolean isConVigilante() {
        return conVigilante;
    }

    public void setConVigilante(boolean conVigilante) {
        this.conVigilante = conVigilante;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    public boolean isIluminacion() {
        return iluminacion;
    }

    public void setIluminacion(boolean iluminacion) {
        this.iluminacion = iluminacion;
    }

    public boolean isSenalizacion() {
        return senalizacion;
    }

    public void setSenalizacion(boolean senalizacion) {
        this.senalizacion = senalizacion;
    }

    public boolean isConPago() {
        return conPago;
    }

    public void setConPago(boolean conPago) {
        this.conPago = conPago;
    }

    // toString
    @Override
    public String toString() {
        return "parqueadero [capacidad=" + capacidad + ", conVigilante=" + conVigilante + ", localizacion="
                + localizacion + ", iluminacion=" + iluminacion + ", senalizacion=" + senalizacion + ", conPago="
                + conPago + "]";
    }
}
