package com.acme.finance.cashmgmt.sweep.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSweepForecastTest {
    @Test
    void startsInDraft() {
        TieredSweepForecast item = TieredSweepForecasts.newTieredSweepForecast("code-552", "title-403");
        assertEquals(TieredSweepForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        TieredSweepForecast item = TieredSweepForecasts.newTieredSweepForecast("code-552", "title-403");
        try {
            item.moveTo(TieredSweepForecastStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredSweepForecastStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredSweepForecast item = TieredSweepForecasts.newTieredSweepForecast("code-552", "title-403");
        item.setStatus(TieredSweepForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredSweepForecastStatus.DRAFT), "move");
    }
}
