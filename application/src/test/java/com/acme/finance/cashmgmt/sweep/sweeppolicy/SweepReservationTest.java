package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepReservationTest {
    @Test
    void startsInCreated() {
        SweepReservation item = SweepReservations.newSweepReservation("code-209", "label-103");
        assertEquals(SweepReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        SweepReservation item = SweepReservations.newSweepReservation("code-209", "label-103");
        try {
            item.moveTo(SweepReservationStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepReservationStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SweepReservation item = SweepReservations.newSweepReservation("code-209", "label-103");
        item.setStatus(SweepReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepReservationStatus.CREATED), "move");
    }
}
