package com.acme.finance.fpna.variance.variancedraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedVarianceMetricTest {
    @Test
    void startsInIdle() {
        CappedVarianceMetric item = CappedVarianceMetrics.newCappedVarianceMetric("code-401", "label-449");
        assertEquals(CappedVarianceMetricStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        CappedVarianceMetric item = CappedVarianceMetrics.newCappedVarianceMetric("code-401", "label-449");
        try {
            item.moveTo(CappedVarianceMetricStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedVarianceMetricStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CappedVarianceMetric item = CappedVarianceMetrics.newCappedVarianceMetric("code-401", "label-449");
        item.setStatus(CappedVarianceMetricStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedVarianceMetricStatus.IDLE), "move");
    }
}
