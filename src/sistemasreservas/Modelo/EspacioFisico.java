/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemasreservas.Modelo;

import java.util.List;

/**
 *
 * @author pc010-
 */
public class EspacioFisico {
    private String codigo;
    private int capacidad;
    private String nombre;
    private List<Reservas> Reservas;

    public List<Reservas> getReservas() {
        return Reservas;
    }

    public void setReservas(List<Reservas> Reservas) {
        this.Reservas = Reservas;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
