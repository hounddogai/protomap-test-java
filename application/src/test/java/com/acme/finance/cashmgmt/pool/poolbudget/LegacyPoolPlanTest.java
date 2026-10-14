package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPoolPlanTest {
    @Test
    void startsInNew() {
        LegacyPoolPlan item = LegacyPoolPlans.newLegacyPoolPlan("code-542", "name-851");
        assertEquals(LegacyPoolPlanStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LegacyPoolPlan item = LegacyPoolPlans.newLegacyPoolPlan("code-542", "name-851");
        try {
            item.moveTo(LegacyPoolPlanStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPoolPlanStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyPoolPlan item = LegacyPoolPlans.newLegacyPoolPlan("code-542", "name-851");
        item.setStatus(LegacyPoolPlanStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPoolPlanStatus.NEW), "move");
    }
}
