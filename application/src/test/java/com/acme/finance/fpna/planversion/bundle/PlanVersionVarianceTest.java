package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionVarianceTest {
    @Test
    void startsInNew() {
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("code-459", "title-129");
        assertEquals(PlanVersionVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("code-459", "title-129");
        try {
            item.moveTo(PlanVersionVarianceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionVarianceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("code-459", "title-129");
        item.setStatus(PlanVersionVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionVarianceStatus.NEW), "move");
    }
}
