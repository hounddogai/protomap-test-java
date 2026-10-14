package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPlanVersionReservationTest {
    @Test
    void startsInIdle() {
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("code-542", "title-735");
        assertEquals(ManualPlanVersionReservationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("code-542", "title-735");
        try {
            item.moveTo(ManualPlanVersionReservationStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPlanVersionReservationStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("code-542", "title-735");
        item.setStatus(ManualPlanVersionReservationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPlanVersionReservationStatus.IDLE), "move");
    }
}
