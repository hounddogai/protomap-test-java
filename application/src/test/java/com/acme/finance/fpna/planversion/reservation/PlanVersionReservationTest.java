package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionReservationTest {
    @Test
    void startsInProposed() {
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("code-503", "title-175");
        assertEquals(PlanVersionReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("code-503", "title-175");
        try {
            item.moveTo(PlanVersionReservationStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionReservationStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("code-503", "title-175");
        item.setStatus(PlanVersionReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionReservationStatus.PROPOSED), "move");
    }
}
