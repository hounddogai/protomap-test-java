package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveForecastAdjustmentTest {
    @Test
    void startsInNew() {
        AdaptiveForecastAdjustment item = AdaptiveForecastAdjustments.newAdaptiveForecastAdjustment("code-227", "title-692");
        assertEquals(AdaptiveForecastAdjustmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        AdaptiveForecastAdjustment item = AdaptiveForecastAdjustments.newAdaptiveForecastAdjustment("code-227", "title-692");
        try {
            item.moveTo(AdaptiveForecastAdjustmentStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveForecastAdjustmentStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AdaptiveForecastAdjustment item = AdaptiveForecastAdjustments.newAdaptiveForecastAdjustment("code-227", "title-692");
        item.setStatus(AdaptiveForecastAdjustmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveForecastAdjustmentStatus.NEW), "move");
    }
}
