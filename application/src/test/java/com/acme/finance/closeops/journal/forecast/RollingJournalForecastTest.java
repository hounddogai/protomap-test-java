package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingJournalForecastTest {
    @Test
    void startsInCreated() {
        RollingJournalForecast item = RollingJournalForecasts.newRollingJournalForecast("code-141", "name-47");
        assertEquals(RollingJournalForecastStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingJournalForecast item = RollingJournalForecasts.newRollingJournalForecast("code-141", "name-47");
        try {
            item.moveTo(RollingJournalForecastStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingJournalForecastStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingJournalForecast item = RollingJournalForecasts.newRollingJournalForecast("code-141", "name-47");
        item.setStatus(RollingJournalForecastStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingJournalForecastStatus.CREATED), "move");
    }
}
