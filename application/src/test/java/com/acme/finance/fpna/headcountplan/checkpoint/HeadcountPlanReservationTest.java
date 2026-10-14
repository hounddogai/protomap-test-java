package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanReservationTest {
    @Test
    void startsInNew() {
        HeadcountPlanReservation item = HeadcountPlanReservations.newHeadcountPlanReservation("code-971", "label-720");
        assertEquals(HeadcountPlanReservationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        HeadcountPlanReservation item = HeadcountPlanReservations.newHeadcountPlanReservation("code-971", "label-720");
        try {
            item.moveTo(HeadcountPlanReservationStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanReservationStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        HeadcountPlanReservation item = HeadcountPlanReservations.newHeadcountPlanReservation("code-971", "label-720");
        item.setStatus(HeadcountPlanReservationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanReservationStatus.NEW), "move");
    }
}
