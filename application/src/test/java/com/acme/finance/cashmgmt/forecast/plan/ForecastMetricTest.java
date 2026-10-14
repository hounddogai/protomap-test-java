package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastMetricTest {
    @Test
    void startsInDraft() {
        ForecastMetric item = ForecastMetrics.newForecastMetric("code-444", "name-554");
        assertEquals(ForecastMetricStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ForecastMetric item = ForecastMetrics.newForecastMetric("code-444", "name-554");
        try {
            item.moveTo(ForecastMetricStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastMetricStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ForecastMetric item = ForecastMetrics.newForecastMetric("code-444", "name-554");
        item.setStatus(ForecastMetricStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastMetricStatus.DRAFT), "move");
    }
}
