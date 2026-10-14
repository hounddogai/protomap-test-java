package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanMetricTest {
    @Test
    void startsInIdle() {
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("code-683", "name-523");
        assertEquals(ScheduledHeadcountPlanMetricStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("code-683", "name-523");
        try {
            item.moveTo(ScheduledHeadcountPlanMetricStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledHeadcountPlanMetricStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("code-683", "name-523");
        item.setStatus(ScheduledHeadcountPlanMetricStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledHeadcountPlanMetricStatus.IDLE), "move");
    }
}
