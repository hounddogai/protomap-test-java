package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSweepForecastTest {
    @Test
    void startsInCreated() {
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("code-608", "name-716");
        assertEquals(RollingSweepForecastStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("code-608", "name-716");
        try {
            item.moveTo(RollingSweepForecastStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingSweepForecastStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("code-608", "name-716");
        item.setStatus(RollingSweepForecastStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingSweepForecastStatus.CREATED), "move");
    }
}
