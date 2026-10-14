package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleReservationTest {
    @Test
    void startsInIdle() {
        PaymentScheduleReservation item = PaymentScheduleReservations.newPaymentScheduleReservation("code-246", "title-553");
        assertEquals(PaymentScheduleReservationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        PaymentScheduleReservation item = PaymentScheduleReservations.newPaymentScheduleReservation("code-246", "title-553");
        try {
            item.moveTo(PaymentScheduleReservationStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleReservationStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PaymentScheduleReservation item = PaymentScheduleReservations.newPaymentScheduleReservation("code-246", "title-553");
        item.setStatus(PaymentScheduleReservationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleReservationStatus.IDLE), "move");
    }
}
