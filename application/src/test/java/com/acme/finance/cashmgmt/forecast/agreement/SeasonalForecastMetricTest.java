package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalForecastMetricTest {
    @Test
    void startsInNew() {
        SeasonalForecastMetric item = SeasonalForecastMetrics.newSeasonalForecastMetric("code-630", "label-801");
        assertEquals(SeasonalForecastMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        SeasonalForecastMetric item = SeasonalForecastMetrics.newSeasonalForecastMetric("code-630", "label-801");
        try {
            item.moveTo(SeasonalForecastMetricStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalForecastMetricStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SeasonalForecastMetric item = SeasonalForecastMetrics.newSeasonalForecastMetric("code-630", "label-801");
        item.setStatus(SeasonalForecastMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalForecastMetricStatus.NEW), "move");
    }
}
