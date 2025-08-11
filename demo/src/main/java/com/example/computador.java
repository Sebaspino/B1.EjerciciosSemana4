package com.example;

public class computador {
    // ATRIBUTOS
    private int precio;
    private String marca;
    private String sistemaOperativo;
    private int discoDuro;
    private int ram;
    private String tipo;

    // CONSTRUCTOR
    public computador(int precio, String marca, String sistemaOperativo, int discoDuro, int ram, String tipo) {
        this.precio = precio;
        this.marca = marca;
        this.sistemaOperativo = sistemaOperativo;
        this.discoDuro = discoDuro;
        this.ram = ram;
        this.tipo = tipo;
    }

    // GETTER
    public int getPrecio() {
        return precio;
    }

    public String getMarca() {
        return marca;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public int getDiscoDuro() {
        return discoDuro;
    }

    public int getRam() {
        return ram;
    }

    public String getTipo() {
        return tipo;
    }

    // SETTER
    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    public void setDiscoDuro(int discoDuro) {
        this.discoDuro = discoDuro;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // toString()
    @Override
    public String toString() {
        return "computador [precio=" + precio + ", marca=" + marca + ", sistemaOperativo=" + sistemaOperativo
                + ", discoDuro=" + discoDuro + ", ram=" + ram + ", tipo=" + tipo + "]";
    }

}
