package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingForecastTest {
    @Test
    void startsInIdle() {
        FilingForecast item = FilingForecasts.newFilingForecast("code-124", "title-971");
        assertEquals(FilingForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        FilingForecast item = FilingForecasts.newFilingForecast("code-124", "title-971");
        try {
            item.moveTo(FilingForecastStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingForecastStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FilingForecast item = FilingForecasts.newFilingForecast("code-124", "title-971");
        item.setStatus(FilingForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingForecastStatus.IDLE), "move");
    }
}
