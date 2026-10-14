package com.acme.finance.fpna.planversion.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPlanVersionVarianceTest {
    @Test
    void startsInProposed() {
        FallbackPlanVersionVariance item = FallbackPlanVersionVariances.newFallbackPlanVersionVariance("code-835", "title-150");
        assertEquals(FallbackPlanVersionVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackPlanVersionVariance item = FallbackPlanVersionVariances.newFallbackPlanVersionVariance("code-835", "title-150");
        try {
            item.moveTo(FallbackPlanVersionVarianceStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPlanVersionVarianceStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackPlanVersionVariance item = FallbackPlanVersionVariances.newFallbackPlanVersionVariance("code-835", "title-150");
        item.setStatus(FallbackPlanVersionVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPlanVersionVarianceStatus.PROPOSED), "move");
    }
}
