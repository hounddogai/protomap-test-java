package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionRollupTest {
    @Test
    void startsInIdle() {
        PlanVersionRollup item = PlanVersionRollups.newPlanVersionRollup("code-726", "title-106");
        assertEquals(PlanVersionRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PlanVersionRollup item = PlanVersionRollups.newPlanVersionRollup("code-726", "title-106");
        try {
            item.moveTo(PlanVersionRollupStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionRollupStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PlanVersionRollup item = PlanVersionRollups.newPlanVersionRollup("code-726", "title-106");
        item.setStatus(PlanVersionRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionRollupStatus.IDLE), "move");
    }
}
