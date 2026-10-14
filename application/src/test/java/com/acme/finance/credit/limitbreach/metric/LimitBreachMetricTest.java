package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachMetricTest {
    @Test
    void startsInOpen() {
        LimitBreachMetric item = LimitBreachMetrics.newLimitBreachMetric("code-714", "name-890");
        assertEquals(LimitBreachMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LimitBreachMetric item = LimitBreachMetrics.newLimitBreachMetric("code-714", "name-890");
        try {
            item.moveTo(LimitBreachMetricStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachMetricStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LimitBreachMetric item = LimitBreachMetrics.newLimitBreachMetric("code-714", "name-890");
        item.setStatus(LimitBreachMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachMetricStatus.OPEN), "move");
    }
}
