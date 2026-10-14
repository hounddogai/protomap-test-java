package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationReservationTest {
    @Test
    void startsInIdle() {
        AmortizationReservation item = AmortizationReservations.newAmortizationReservation("code-35", "name-607");
        assertEquals(AmortizationReservationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        AmortizationReservation item = AmortizationReservations.newAmortizationReservation("code-35", "name-607");
        try {
            item.moveTo(AmortizationReservationStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationReservationStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AmortizationReservation item = AmortizationReservations.newAmortizationReservation("code-35", "name-607");
        item.setStatus(AmortizationReservationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationReservationStatus.IDLE), "move");
    }
}
