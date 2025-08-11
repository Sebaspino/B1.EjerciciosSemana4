package com.example;

public class estudiante {

    // ATRIBUTOS
    private String nombre;
    private String apellido;
    private String id;
    private int edad;
    private String curso;
    private int semestre;

    // CONSTRUCTOR
    public estudiante(String nombre, String apellido, String id, int edad, String curso, int semestre) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.edad = edad;
        this.curso = curso;
        this.semestre = semestre;
    }

    //GETTER - SETTER

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    // toString()

    @Override
    public String toString() {
        return "estudiante [nombre=" + nombre + ", apellido=" + apellido + ", id=" + id + ", edad=" + edad + ", curso="
                + curso + ", semestre=" + semestre + "]";
    }
}
