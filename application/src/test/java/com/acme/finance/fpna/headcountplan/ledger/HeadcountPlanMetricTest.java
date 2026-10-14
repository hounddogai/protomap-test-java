package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMetricTest {
    @Test
    void startsInPlanned() {
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("code-600", "title-76");
        assertEquals(HeadcountPlanMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("code-600", "title-76");
        try {
            item.moveTo(HeadcountPlanMetricStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanMetricStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("code-600", "title-76");
        item.setStatus(HeadcountPlanMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanMetricStatus.PLANNED), "move");
    }
}
