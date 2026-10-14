package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalJournalForecastTest {
    @Test
    void startsInRequested() {
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("code-776", "label-981");
        assertEquals(SeasonalJournalForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("code-776", "label-981");
        try {
            item.moveTo(SeasonalJournalForecastStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalJournalForecastStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("code-776", "label-981");
        item.setStatus(SeasonalJournalForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalJournalForecastStatus.REQUESTED), "move");
    }
}
