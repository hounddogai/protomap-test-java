package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingForecastTest {
    @Test
    void startsInIdle() {
        StrictFilingForecast item = StrictFilingForecasts.newStrictFilingForecast("code-239", "label-696");
        assertEquals(StrictFilingForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        StrictFilingForecast item = StrictFilingForecasts.newStrictFilingForecast("code-239", "label-696");
        try {
            item.moveTo(StrictFilingForecastStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictFilingForecastStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictFilingForecast item = StrictFilingForecasts.newStrictFilingForecast("code-239", "label-696");
        item.setStatus(StrictFilingForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictFilingForecastStatus.IDLE), "move");
    }
}
