package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAmortizationReservationTest {
    @Test
    void startsInIdle() {
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("code-556", "title-580");
        assertEquals(WeightedAmortizationReservationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("code-556", "title-580");
        try {
            item.moveTo(WeightedAmortizationReservationStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAmortizationReservationStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("code-556", "title-580");
        item.setStatus(WeightedAmortizationReservationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAmortizationReservationStatus.IDLE), "move");
    }
}
