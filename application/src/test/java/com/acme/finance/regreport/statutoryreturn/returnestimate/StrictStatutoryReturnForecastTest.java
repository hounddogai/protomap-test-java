package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnForecastTest {
    @Test
    void startsInNew() {
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("code-236", "title-253");
        assertEquals(StrictStatutoryReturnForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("code-236", "title-253");
        try {
            item.moveTo(StrictStatutoryReturnForecastStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictStatutoryReturnForecastStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("code-236", "title-253");
        item.setStatus(StrictStatutoryReturnForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictStatutoryReturnForecastStatus.NEW), "move");
    }
}
