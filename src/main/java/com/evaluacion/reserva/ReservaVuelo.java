package com.evaluacion.reserva;


import java.time.LocalDate;

public class ReservaVuelo {

    public static String registrarReserva(String codigo, String nombre, String pasaporte, int asientos, LocalDate fecha) {

        // código
        if (!codigo.matches("[A-Z]{3}[0-9]{3}")) {
            return "Ingrese un código de reserva válido";
        }

        // nombre
        if (nombre == null || !nombre.matches("[a-zA-Z]+") || nombre.length() < 5) {
            return "El nombre del pasajero debe tener al menos cinco caracteres alfabéticos";
        }

        // pasaporte
        if (pasaporte == null || !pasaporte.matches("[a-zA-Z0-9]{8,10}")) {
            return "Ingrese un número de pasaporte válido";
        }

        // asientos
        if (asientos <= 0) {
            return "La cantidad de asientos debe ser mayor a cero";
        }

        // fecha
        if (fecha == null || !fecha.isAfter(LocalDate.now())) {
            return "La fecha del vuelo debe ser posterior a la fecha actual";
        }

        return "La reserva ha sido registrada correctamente";
    }



}
