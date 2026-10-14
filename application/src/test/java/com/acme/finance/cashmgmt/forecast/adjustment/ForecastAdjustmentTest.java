package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAdjustmentTest {
    @Test
    void startsInCreated() {
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("code-890", "label-192");
        assertEquals(ForecastAdjustmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("code-890", "label-192");
        try {
            item.moveTo(ForecastAdjustmentStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastAdjustmentStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("code-890", "label-192");
        item.setStatus(ForecastAdjustmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastAdjustmentStatus.CREATED), "move");
    }
}
