package com.acme.finance.closeops.journal.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalForecastTest {
    @Test
    void startsInPlanned() {
        JournalForecast item = JournalForecasts.newJournalForecast("code-349", "name-723");
        assertEquals(JournalForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        JournalForecast item = JournalForecasts.newJournalForecast("code-349", "name-723");
        try {
            item.moveTo(JournalForecastStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalForecastStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        JournalForecast item = JournalForecasts.newJournalForecast("code-349", "name-723");
        item.setStatus(JournalForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalForecastStatus.PLANNED), "move");
    }
}
