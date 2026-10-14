package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastVarianceTest {
    @Test
    void startsInRequested() {
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("code-469", "label-903");
        assertEquals(WeightedForecastVarianceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("code-469", "label-903");
        try {
            item.moveTo(WeightedForecastVarianceStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedForecastVarianceStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("code-469", "label-903");
        item.setStatus(WeightedForecastVarianceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedForecastVarianceStatus.REQUESTED), "move");
    }
}
