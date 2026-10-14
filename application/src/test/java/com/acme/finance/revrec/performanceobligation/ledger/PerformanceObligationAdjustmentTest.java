package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAdjustmentTest {
    @Test
    void startsInCreated() {
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("code-957", "label-629");
        assertEquals(PerformanceObligationAdjustmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("code-957", "label-629");
        try {
            item.moveTo(PerformanceObligationAdjustmentStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationAdjustmentStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("code-957", "label-629");
        item.setStatus(PerformanceObligationAdjustmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationAdjustmentStatus.CREATED), "move");
    }
}
