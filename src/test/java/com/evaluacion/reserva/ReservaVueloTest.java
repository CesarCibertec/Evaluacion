package com.evaluacion.reserva;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class ReservaVueloTest {

    @Test
    public void testCodigoInvalido() {
        String res = ReservaVuelo.registrarReserva(
                "abc123",
                "Carlos",
                "ABC12345",
                1,
                LocalDate.now().plusDays(1)
        );

        assertEquals("Ingrese un código de reserva válido", res);
    }

    @Test
    public void testNombreInvalido() {
        String res = ReservaVuelo.registrarReserva(
                "ABC123",
                "Ana",
                "ABC12345",
                1,
                LocalDate.now().plusDays(1)
        );

        assertEquals("El nombre del pasajero debe tener al menos cinco caracteres alfabéticos", res);
    }

    @Test
    public void testPasaporteInvalido() {
        String res = ReservaVuelo.registrarReserva(
                "ABC123",
                "Carlos",
                "123",
                1,
                LocalDate.now().plusDays(1)
        );

        assertEquals("Ingrese un número de pasaporte válido", res);
    }


    @Test
    public void testAsientosInvalidos() {
        String res = ReservaVuelo.registrarReserva(
                "ABC123",
                "Carlos",
                "ABC12345",
                0,
                LocalDate.now().plusDays(1)
        );

        assertEquals("La cantidad de asientos debe ser mayor a cero", res);
    }

    @Test
    public void testFechaInvalida() {
        String res = ReservaVuelo.registrarReserva(
                "ABC123",
                "Carlos",
                "ABC12345",
                1,
                LocalDate.now().minusDays(1)
        );

        assertEquals("La fecha del vuelo debe ser posterior a la fecha actual", res);
    }

    @Test
    public void testReservaCorrecta() {
        String res = ReservaVuelo.registrarReserva(
                "ABC123",
                "Carlos",
                "ABC12345",
                2,
                LocalDate.now().plusDays(2)
        );

        assertEquals("La reserva ha sido registrada correctamente", res);
    }
}
