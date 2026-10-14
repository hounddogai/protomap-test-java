package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingMetricTest {
    @Test
    void startsInIdle() {
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("code-918", "name-263");
        assertEquals(RollingFilingMetricStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("code-918", "name-263");
        try {
            item.moveTo(RollingFilingMetricStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFilingMetricStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("code-918", "name-263");
        item.setStatus(RollingFilingMetricStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFilingMetricStatus.IDLE), "move");
    }
}
