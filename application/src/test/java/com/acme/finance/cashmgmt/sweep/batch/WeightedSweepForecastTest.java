package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSweepForecastTest {
    @Test
    void startsInCreated() {
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("code-883", "label-226");
        assertEquals(WeightedSweepForecastStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("code-883", "label-226");
        try {
            item.moveTo(WeightedSweepForecastStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedSweepForecastStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("code-883", "label-226");
        item.setStatus(WeightedSweepForecastStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedSweepForecastStatus.CREATED), "move");
    }
}
