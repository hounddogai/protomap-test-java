package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseForecastTest {
    @Test
    void startsInNew() {
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("code-700", "name-560");
        assertEquals(PeriodCloseForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("code-700", "name-560");
        try {
            item.moveTo(PeriodCloseForecastStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseForecastStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("code-700", "name-560");
        item.setStatus(PeriodCloseForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseForecastStatus.NEW), "move");
    }
}
