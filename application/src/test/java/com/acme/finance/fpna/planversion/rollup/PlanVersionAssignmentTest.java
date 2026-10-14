package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAssignmentTest {
    @Test
    void startsInIdle() {
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("code-112", "label-45");
        assertEquals(PlanVersionAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("code-112", "label-45");
        try {
            item.moveTo(PlanVersionAssignmentStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionAssignmentStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("code-112", "label-45");
        item.setStatus(PlanVersionAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionAssignmentStatus.IDLE), "move");
    }
}
