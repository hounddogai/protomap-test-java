package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredJournalForecastTest {
    @Test
    void startsInOpen() {
        TieredJournalForecast item = TieredJournalForecasts.newTieredJournalForecast("code-994", "label-690");
        assertEquals(TieredJournalForecastStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        TieredJournalForecast item = TieredJournalForecasts.newTieredJournalForecast("code-994", "label-690");
        try {
            item.moveTo(TieredJournalForecastStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredJournalForecastStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredJournalForecast item = TieredJournalForecasts.newTieredJournalForecast("code-994", "label-690");
        item.setStatus(TieredJournalForecastStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredJournalForecastStatus.OPEN), "move");
    }
}
