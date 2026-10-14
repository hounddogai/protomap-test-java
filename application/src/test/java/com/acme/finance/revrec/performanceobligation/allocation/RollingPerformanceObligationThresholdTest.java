package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdTest {
    @Test
    void startsInCreated() {
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("code-721", "label-15");
        assertEquals(RollingPerformanceObligationThresholdStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("code-721", "label-15");
        try {
            item.moveTo(RollingPerformanceObligationThresholdStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingPerformanceObligationThresholdStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("code-721", "label-15");
        item.setStatus(RollingPerformanceObligationThresholdStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingPerformanceObligationThresholdStatus.CREATED), "move");
    }
}
