package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPlanVersionReservationTest {
    @Test
    void startsInDraft() {
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("code-878", "title-516");
        assertEquals(StrictPlanVersionReservationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("code-878", "title-516");
        try {
            item.moveTo(StrictPlanVersionReservationStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPlanVersionReservationStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("code-878", "title-516");
        item.setStatus(StrictPlanVersionReservationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPlanVersionReservationStatus.DRAFT), "move");
    }
}
