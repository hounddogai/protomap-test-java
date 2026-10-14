package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationReservationTest {
    @Test
    void startsInPlanned() {
        PrimaryConsolidationReservation item = PrimaryConsolidationReservations.newPrimaryConsolidationReservation("code-809", "name-819");
        assertEquals(PrimaryConsolidationReservationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PrimaryConsolidationReservation item = PrimaryConsolidationReservations.newPrimaryConsolidationReservation("code-809", "name-819");
        try {
            item.moveTo(PrimaryConsolidationReservationStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryConsolidationReservationStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryConsolidationReservation item = PrimaryConsolidationReservations.newPrimaryConsolidationReservation("code-809", "name-819");
        item.setStatus(PrimaryConsolidationReservationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryConsolidationReservationStatus.PLANNED), "move");
    }
}
