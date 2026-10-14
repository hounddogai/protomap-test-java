package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceMetricTest {
    @Test
    void startsInDraft() {
        VarianceMetric item = VarianceMetrics.newVarianceMetric("code-24", "label-724");
        assertEquals(VarianceMetricStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        VarianceMetric item = VarianceMetrics.newVarianceMetric("code-24", "label-724");
        try {
            item.moveTo(VarianceMetricStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceMetricStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        VarianceMetric item = VarianceMetrics.newVarianceMetric("code-24", "label-724");
        item.setStatus(VarianceMetricStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceMetricStatus.DRAFT), "move");
    }
}
