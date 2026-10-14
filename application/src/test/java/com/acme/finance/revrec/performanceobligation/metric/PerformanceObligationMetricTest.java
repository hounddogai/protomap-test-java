package com.acme.finance.revrec.performanceobligation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationMetricTest {
    @Test
    void startsInPlanned() {
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("code-703", "title-43");
        assertEquals(PerformanceObligationMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("code-703", "title-43");
        try {
            item.moveTo(PerformanceObligationMetricStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationMetricStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("code-703", "title-43");
        item.setStatus(PerformanceObligationMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationMetricStatus.PLANNED), "move");
    }
}
