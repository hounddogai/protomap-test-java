package com.acme.finance.fpna.headcountplan.defaultplanledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanAdjustmentTest {
    @Test
    void startsInProposed() {
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("code-893", "name-644");
        assertEquals(FallbackHeadcountPlanAdjustmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("code-893", "name-644");
        try {
            item.moveTo(FallbackHeadcountPlanAdjustmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackHeadcountPlanAdjustmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("code-893", "name-644");
        item.setStatus(FallbackHeadcountPlanAdjustmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackHeadcountPlanAdjustmentStatus.PROPOSED), "move");
    }
}
