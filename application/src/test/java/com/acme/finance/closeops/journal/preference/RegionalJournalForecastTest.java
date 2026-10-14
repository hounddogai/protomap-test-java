package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalForecastTest {
    @Test
    void startsInIdle() {
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("code-325", "title-855");
        assertEquals(RegionalJournalForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("code-325", "title-855");
        try {
            item.moveTo(RegionalJournalForecastStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalJournalForecastStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("code-325", "title-855");
        item.setStatus(RegionalJournalForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalJournalForecastStatus.IDLE), "move");
    }
}
