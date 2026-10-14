package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictForecastMetricTest {
    @Test
    void startsInCreated() {
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("code-290", "title-133");
        assertEquals(StrictForecastMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("code-290", "title-133");
        try {
            item.moveTo(StrictForecastMetricStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictForecastMetricStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("code-290", "title-133");
        item.setStatus(StrictForecastMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictForecastMetricStatus.CREATED), "move");
    }
}
