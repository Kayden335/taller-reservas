# HU-02 · Cancelar una reserva

Como estudiante quiero cancelar una reserva de laboratorio para liberar el horario cuando ya no necesite utilizarlo.

## Criterios de aceptación

- CA-06 · Cancelación a tiempo.
  Dado un estudiante con una reserva existente, cuando solicita cancelarla con la anticipación requerida, entonces el sistema cancela la reserva.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]

- CA-07 · Cancelación tardía.
  Dado un estudiante con una reserva existente, cuando intenta cancelarla fuera del plazo permitido, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».

- CA-08 · Reserva de otra persona.
  Dado un estudiante y una reserva perteneciente a otro estudiante, cuando intenta cancelarla, entonces [COMPLETAR].
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]

- CA-09 · Reserva inexistente.
  Dado un identificador de reserva inexistente, cuando el estudiante intenta cancelarla, entonces el sistema rechaza la operación con el mensaje «[COMPLETAR]».

## Fuera de alcance

- Modificar la fecha, hora o laboratorio de una reserva existente.

