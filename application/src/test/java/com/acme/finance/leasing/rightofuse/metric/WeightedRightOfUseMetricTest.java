package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseMetricTest {
    @Test
    void startsInNew() {
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("code-17", "label-14");
        assertEquals(WeightedRightOfUseMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("code-17", "label-14");
        try {
            item.moveTo(WeightedRightOfUseMetricStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedRightOfUseMetricStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("code-17", "label-14");
        item.setStatus(WeightedRightOfUseMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedRightOfUseMetricStatus.NEW), "move");
    }
}
