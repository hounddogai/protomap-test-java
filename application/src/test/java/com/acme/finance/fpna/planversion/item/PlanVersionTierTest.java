package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionTierTest {
    @Test
    void startsInIdle() {
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("code-148", "label-474");
        assertEquals(PlanVersionTierStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("code-148", "label-474");
        try {
            item.moveTo(PlanVersionTierStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionTierStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("code-148", "label-474");
        item.setStatus(PlanVersionTierStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionTierStatus.IDLE), "move");
    }
}
