package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionWindowTest {
    @Test
    void startsInNew() {
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("code-172", "name-583");
        assertEquals(PlanVersionWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("code-172", "name-583");
        try {
            item.moveTo(PlanVersionWindowStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionWindowStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("code-172", "name-583");
        item.setStatus(PlanVersionWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionWindowStatus.NEW), "move");
    }
}
