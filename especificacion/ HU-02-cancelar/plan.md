# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- La hora actual se recibe mediante el parámetro `ahora`, sin utilizar `LocalDateTime.now()`.
- CA-07: lanzar `IllegalStateException` por cancelación tardía.
- CA-08: lanzar `IllegalArgumentException` por intentar cancelar una reserva ajena.
- CA-09: lanzar `IllegalArgumentException` cuando la reserva no existe.
- CA-06: eliminar la reserva de la lista para liberar el laboratorio y recuperar el cupo del estudiante.
- Los mensajes de error deben coincidir exactamente con la especificación.

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`.
- Utilizar JUnit 4, fechas fijas y al menos una prueba por criterio de aceptación.
-
