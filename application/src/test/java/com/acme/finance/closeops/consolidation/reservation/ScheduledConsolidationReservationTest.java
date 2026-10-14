package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationReservationTest {
    @Test
    void startsInPlanned() {
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("code-695", "label-13");
        assertEquals(ScheduledConsolidationReservationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("code-695", "label-13");
        try {
            item.moveTo(ScheduledConsolidationReservationStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledConsolidationReservationStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("code-695", "label-13");
        item.setStatus(ScheduledConsolidationReservationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledConsolidationReservationStatus.PLANNED), "move");
    }
}
