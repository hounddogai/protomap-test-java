package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRollupTest {
    @Test
    void startsInIdle() {
        ScheduledPlanVersionRollup item = ScheduledPlanVersionRollups.newScheduledPlanVersionRollup("code-483", "label-452");
        assertEquals(ScheduledPlanVersionRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        ScheduledPlanVersionRollup item = ScheduledPlanVersionRollups.newScheduledPlanVersionRollup("code-483", "label-452");
        try {
            item.moveTo(ScheduledPlanVersionRollupStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPlanVersionRollupStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduledPlanVersionRollup item = ScheduledPlanVersionRollups.newScheduledPlanVersionRollup("code-483", "label-452");
        item.setStatus(ScheduledPlanVersionRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPlanVersionRollupStatus.IDLE), "move");
    }
}
