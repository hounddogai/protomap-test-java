package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionMetricTest {
    @Test
    void startsInPlanned() {
        DistributionMetric item = DistributionMetrics.newDistributionMetric("code-56", "name-962");
        assertEquals(DistributionMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        DistributionMetric item = DistributionMetrics.newDistributionMetric("code-56", "name-962");
        try {
            item.moveTo(DistributionMetricStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionMetricStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DistributionMetric item = DistributionMetrics.newDistributionMetric("code-56", "name-962");
        item.setStatus(DistributionMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionMetricStatus.PLANNED), "move");
    }
}
