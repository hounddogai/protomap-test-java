package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPoolMetricTest {
    @Test
    void startsInNew() {
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("code-811", "label-941");
        assertEquals(SeasonalPoolMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("code-811", "label-941");
        try {
            item.moveTo(SeasonalPoolMetricStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalPoolMetricStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("code-811", "label-941");
        item.setStatus(SeasonalPoolMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalPoolMetricStatus.NEW), "move");
    }
}
