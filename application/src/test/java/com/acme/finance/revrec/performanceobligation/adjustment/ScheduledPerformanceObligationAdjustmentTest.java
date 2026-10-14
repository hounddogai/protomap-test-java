package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPerformanceObligationAdjustmentTest {
    @Test
    void startsInDraft() {
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment(
                "code-583",
                "name-246");
        assertEquals(ScheduledPerformanceObligationAdjustmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment(
                "code-583",
                "name-246");
        try {
            item.moveTo(ScheduledPerformanceObligationAdjustmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPerformanceObligationAdjustmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment(
                "code-583",
                "name-246");
        item.setStatus(ScheduledPerformanceObligationAdjustmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPerformanceObligationAdjustmentStatus.DRAFT), "move");
    }
}
