package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepForecastTest {
    @Test
    void startsInPlanned() {
        SweepForecast item = SweepForecasts.newSweepForecast("code-316", "title-415");
        assertEquals(SweepForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        SweepForecast item = SweepForecasts.newSweepForecast("code-316", "title-415");
        try {
            item.moveTo(SweepForecastStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepForecastStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SweepForecast item = SweepForecasts.newSweepForecast("code-316", "title-415");
        item.setStatus(SweepForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepForecastStatus.PLANNED), "move");
    }
}
