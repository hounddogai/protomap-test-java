package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusReservationTest {
    @Test
    void startsInPlanned() {
        NexusReservation item = NexusReservations.newNexusReservation("code-92", "label-480");
        assertEquals(NexusReservationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        NexusReservation item = NexusReservations.newNexusReservation("code-92", "label-480");
        try {
            item.moveTo(NexusReservationStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusReservationStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        NexusReservation item = NexusReservations.newNexusReservation("code-92", "label-480");
        item.setStatus(NexusReservationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusReservationStatus.PLANNED), "move");
    }
}
