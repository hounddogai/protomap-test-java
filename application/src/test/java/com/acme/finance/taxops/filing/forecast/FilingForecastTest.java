package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingForecastTest {
    @Test
    void startsInIdle() {
        FilingForecast item = FilingForecasts.newFilingForecast("code-745", "label-883");
        assertEquals(FilingForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        FilingForecast item = FilingForecasts.newFilingForecast("code-745", "label-883");
        try {
            item.moveTo(FilingForecastStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingForecastStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FilingForecast item = FilingForecasts.newFilingForecast("code-745", "label-883");
        item.setStatus(FilingForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingForecastStatus.IDLE), "move");
    }
}
