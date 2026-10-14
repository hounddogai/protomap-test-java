package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAmortizationReservationTest {
    @Test
    void startsInCreated() {
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("code-21", "label-952");
        assertEquals(CappedAmortizationReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("code-21", "label-952");
        try {
            item.moveTo(CappedAmortizationReservationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedAmortizationReservationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("code-21", "label-952");
        item.setStatus(CappedAmortizationReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedAmortizationReservationStatus.CREATED), "move");
    }
}
