package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepForecastTest {
    @Test
    void startsInCreated() {
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("code-92", "name-17");
        assertEquals(PrimarySweepForecastStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("code-92", "name-17");
        try {
            item.moveTo(PrimarySweepForecastStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimarySweepForecastStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("code-92", "name-17");
        item.setStatus(PrimarySweepForecastStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimarySweepForecastStatus.CREATED), "move");
    }
}
