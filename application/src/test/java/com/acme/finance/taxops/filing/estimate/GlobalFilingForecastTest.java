package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingForecastTest {
    @Test
    void startsInIdle() {
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("code-828", "title-420");
        assertEquals(GlobalFilingForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("code-828", "title-420");
        try {
            item.moveTo(GlobalFilingForecastStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalFilingForecastStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("code-828", "title-420");
        item.setStatus(GlobalFilingForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalFilingForecastStatus.IDLE), "move");
    }
}
