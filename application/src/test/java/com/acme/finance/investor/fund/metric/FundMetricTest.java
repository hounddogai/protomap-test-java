package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundMetricTest {
    @Test
    void startsInPlanned() {
        FundMetric item = FundMetrics.newFundMetric("code-426", "name-936");
        assertEquals(FundMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FundMetric item = FundMetrics.newFundMetric("code-426", "name-936");
        try {
            item.moveTo(FundMetricStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundMetricStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FundMetric item = FundMetrics.newFundMetric("code-426", "name-936");
        item.setStatus(FundMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundMetricStatus.PLANNED), "move");
    }
}
