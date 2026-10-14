package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastThresholdTest {
    @Test
    void startsInCreated() {
        ForecastThreshold item = ForecastThresholds.newForecastThreshold("code-204", "label-530");
        assertEquals(ForecastThresholdStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ForecastThreshold item = ForecastThresholds.newForecastThreshold("code-204", "label-530");
        try {
            item.moveTo(ForecastThresholdStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastThresholdStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ForecastThreshold item = ForecastThresholds.newForecastThreshold("code-204", "label-530");
        item.setStatus(ForecastThresholdStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastThresholdStatus.CREATED), "move");
    }
}
