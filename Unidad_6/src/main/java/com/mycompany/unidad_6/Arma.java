package com.mycompany.unidad_6;

public class Arma {

    private int id;
    private String nombre;
    private int rareza;
    private String tipo;
    private String material;

    private float nivelBase;
    private float ataqueBase;
    private float subStat;

    public Arma() {
    }

    public Arma(int id, String nombre, int rareza, String tipo, String material, float nivelBase, float ataqueBase, float subStat) {
        this.id = id;
        this.nombre = nombre;
        this.rareza = rareza;
        this.tipo = tipo;
        this.material = material;
        this.nivelBase = nivelBase;
        this.ataqueBase = ataqueBase;
        this.subStat = subStat;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getRareza() {
        return rareza;
    }

    public void setRareza(int rareza) {
        this.rareza = rareza;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public float getNivelBase() {
        return nivelBase;
    }

    public void setNivelBase(float nivelBase) {
        this.nivelBase = nivelBase;
    }

    public float getAtaqueBase() {
        return ataqueBase;
    }

    public void setAtaqueBase(float ataqueBase) {
        this.ataqueBase = ataqueBase;
    }

    public float getSubStat() {
        return subStat;
    }

    public void setSubStat(float subStat) {
        this.subStat = subStat;
    }

    @Override
    public String toString() {
        return String.format("%-3d | %-20s | Rareza: %d | Tipo: %s | Material: %s", id, nombre, rareza, tipo, material);
    }
}
