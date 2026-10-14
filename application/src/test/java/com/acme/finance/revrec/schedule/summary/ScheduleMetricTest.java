package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleMetricTest {
    @Test
    void startsInCreated() {
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("code-250", "title-994");
        assertEquals(ScheduleMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("code-250", "title-994");
        try {
            item.moveTo(ScheduleMetricStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleMetricStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("code-250", "title-994");
        item.setStatus(ScheduleMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleMetricStatus.CREATED), "move");
    }
}
