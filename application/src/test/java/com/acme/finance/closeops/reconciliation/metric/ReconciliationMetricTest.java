package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationMetricTest {
    @Test
    void startsInRequested() {
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("code-229", "label-897");
        assertEquals(ReconciliationMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("code-229", "label-897");
        try {
            item.moveTo(ReconciliationMetricStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationMetricStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("code-229", "label-897");
        item.setStatus(ReconciliationMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationMetricStatus.REQUESTED), "move");
    }
}
