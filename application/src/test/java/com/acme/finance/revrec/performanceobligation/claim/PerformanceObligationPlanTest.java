package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationPlanTest {
    @Test
    void startsInCreated() {
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("code-514", "label-614");
        assertEquals(PerformanceObligationPlanStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("code-514", "label-614");
        try {
            item.moveTo(PerformanceObligationPlanStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationPlanStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("code-514", "label-614");
        item.setStatus(PerformanceObligationPlanStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationPlanStatus.CREATED), "move");
    }
}
