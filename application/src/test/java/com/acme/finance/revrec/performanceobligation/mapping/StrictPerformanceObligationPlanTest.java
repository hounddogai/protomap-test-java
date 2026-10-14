package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanTest {
    @Test
    void startsInNew() {
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("code-563", "title-68");
        assertEquals(StrictPerformanceObligationPlanStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("code-563", "title-68");
        try {
            item.moveTo(StrictPerformanceObligationPlanStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPerformanceObligationPlanStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("code-563", "title-68");
        item.setStatus(StrictPerformanceObligationPlanStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPerformanceObligationPlanStatus.NEW), "move");
    }
}
