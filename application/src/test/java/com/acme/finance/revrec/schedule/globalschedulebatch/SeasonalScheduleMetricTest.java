package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalScheduleMetricTest {
    @Test
    void startsInNew() {
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("code-320", "name-633");
        assertEquals(SeasonalScheduleMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("code-320", "name-633");
        try {
            item.moveTo(SeasonalScheduleMetricStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalScheduleMetricStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("code-320", "name-633");
        item.setStatus(SeasonalScheduleMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalScheduleMetricStatus.NEW), "move");
    }
}
