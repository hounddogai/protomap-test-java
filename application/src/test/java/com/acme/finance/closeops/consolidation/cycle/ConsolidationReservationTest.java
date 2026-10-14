package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationReservationTest {
    @Test
    void startsInProposed() {
        ConsolidationReservation item = ConsolidationReservations.newConsolidationReservation("code-763", "label-454");
        assertEquals(ConsolidationReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ConsolidationReservation item = ConsolidationReservations.newConsolidationReservation("code-763", "label-454");
        try {
            item.moveTo(ConsolidationReservationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationReservationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ConsolidationReservation item = ConsolidationReservations.newConsolidationReservation("code-763", "label-454");
        item.setStatus(ConsolidationReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationReservationStatus.PROPOSED), "move");
    }
}
