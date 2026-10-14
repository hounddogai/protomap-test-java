package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationRollupTest {
    @Test
    void startsInNew() {
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("code-529", "title-427");
        assertEquals(PerformanceObligationRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("code-529", "title-427");
        try {
            item.moveTo(PerformanceObligationRollupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationRollupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("code-529", "title-427");
        item.setStatus(PerformanceObligationRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationRollupStatus.NEW), "move");
    }
}
