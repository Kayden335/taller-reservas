package reservas;

import static org.junit.Assert.*;
import java.time.LocalDateTime;
import org.junit.Test;

public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();

    private final LocalDateTime inicio =
            LocalDateTime.of(2026, 12, 10, 9, 0);

    @Test
    public void cancelarExactamenteUnaHoraAntes() {
        // Verifica: CA-06
        Reserva r = servicio.reservar("ana", "LAB-1", inicio, 1);
        servicio.reservar("ana", "LAB-2", inicio, 1);

        servicio.cancelar(r.getId(), "ana", inicio.minusHours(1));

        assertNull(servicio.buscar(r.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("ana").size());

        servicio.reservar("ana", "LAB-1", inicio, 1);
        assertEquals(2, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarConMasDeUnaHora() {
        // Verifica: CA-06
        Reserva r = servicio.reservar("ana", "LAB-1", inicio, 1);

        servicio.cancelar(r.getId(), "ana", inicio.minusHours(2));

        assertNull(servicio.buscar(r.getId()));
    }

    @Test
    public void cancelacionTardiaSeRechaza() {
        // Verifica: CA-07
        Reserva r = servicio.reservar("ana", "LAB-1", inicio, 1);

        IllegalStateException e = assertThrows(
                IllegalStateException.class,
                () -> servicio.cancelar(r.getId(), "ana",
                        inicio.minusMinutes(59)));

        assertEquals(
                "Solo se puede cancelar con al menos 1 hora de anticipación.",
                e.getMessage());

        assertNotNull(servicio.buscar(r.getId()));
    }

    @Test
    public void cancelarReservaAjenaSeRechaza() {
        // Verifica: CA-08
        Reserva r = servicio.reservar("ana", "LAB-1", inicio, 1);

        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(r.getId(), "luis",
                        inicio.minusHours(2)));

        assertEquals(
                "Solo quien hizo la reserva puede cancelarla",
                e.getMessage());

        assertNotNull(servicio.buscar(r.getId()));
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana",
                        inicio.minusHours(2)));

        assertEquals("La reserva no existe.", e.getMessage());
    }
}
