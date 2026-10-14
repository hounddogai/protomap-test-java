package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolMetricTest {
    @Test
    void startsInDraft() {
        PoolMetric item = PoolMetrics.newPoolMetric("code-150", "label-23");
        assertEquals(PoolMetricStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PoolMetric item = PoolMetrics.newPoolMetric("code-150", "label-23");
        try {
            item.moveTo(PoolMetricStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolMetricStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PoolMetric item = PoolMetrics.newPoolMetric("code-150", "label-23");
        item.setStatus(PoolMetricStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolMetricStatus.DRAFT), "move");
    }
}
