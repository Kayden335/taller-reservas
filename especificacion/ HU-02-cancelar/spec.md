# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el horario cuando ya no necesite utilizarlo.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante con una reserva propia existente, cuando solicita cancelarla con al menos 1 hora de anticipación al inicio, incluyendo exactamente 1 hora, entonces el sistema cancela la reserva, libera el laboratorio en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva propia existente, cuando intenta cancelarla con menos de 1 hora de anticipación al inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación.»
- **CA-08 · Reserva de otra persona.** Dado un estudiante y una reserva perteneciente a otro estudiante, cuando intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva inexistente, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe.»

## Fuera de alcance

- Modificar la fecha, hora o laboratorio de una reserva existente.
-
