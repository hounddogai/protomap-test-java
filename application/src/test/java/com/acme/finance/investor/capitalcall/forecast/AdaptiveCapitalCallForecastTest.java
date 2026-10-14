package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallForecastTest {
    @Test
    void startsInOpen() {
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("code-205", "title-539");
        assertEquals(AdaptiveCapitalCallForecastStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("code-205", "title-539");
        try {
            item.moveTo(AdaptiveCapitalCallForecastStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCapitalCallForecastStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("code-205", "title-539");
        item.setStatus(AdaptiveCapitalCallForecastStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCapitalCallForecastStatus.OPEN), "move");
    }
}
