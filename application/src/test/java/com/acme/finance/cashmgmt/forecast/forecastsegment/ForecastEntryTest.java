package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastEntryTest {
    @Test
    void startsInPlanned() {
        ForecastEntry item = ForecastEntries.newForecastEntry("code-374", "name-803");
        assertEquals(ForecastEntryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ForecastEntry item = ForecastEntries.newForecastEntry("code-374", "name-803");
        try {
            item.moveTo(ForecastEntryStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastEntryStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ForecastEntry item = ForecastEntries.newForecastEntry("code-374", "name-803");
        item.setStatus(ForecastEntryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastEntryStatus.PLANNED), "move");
    }
}
