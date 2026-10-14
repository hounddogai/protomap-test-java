package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultForecastTierTest {
    @Test
    void startsInNew() {
        DefaultForecastTier item = DefaultForecastTiers.newDefaultForecastTier("code-615", "label-757");
        assertEquals(DefaultForecastTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        DefaultForecastTier item = DefaultForecastTiers.newDefaultForecastTier("code-615", "label-757");
        try {
            item.moveTo(DefaultForecastTierStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultForecastTierStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultForecastTier item = DefaultForecastTiers.newDefaultForecastTier("code-615", "label-757");
        item.setStatus(DefaultForecastTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultForecastTierStatus.NEW), "move");
    }
}
