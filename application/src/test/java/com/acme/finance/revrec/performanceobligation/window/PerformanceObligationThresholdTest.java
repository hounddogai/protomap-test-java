package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationThresholdTest {
    @Test
    void startsInDraft() {
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("code-886", "label-599");
        assertEquals(PerformanceObligationThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("code-886", "label-599");
        try {
            item.moveTo(PerformanceObligationThresholdStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationThresholdStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("code-886", "label-599");
        item.setStatus(PerformanceObligationThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationThresholdStatus.DRAFT), "move");
    }
}
