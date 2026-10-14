package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalJournalDraftTest {
    @Test
    void startsInIdle() {
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("code-171", "title-549");
        assertEquals(SeasonalJournalDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("code-171", "title-549");
        try {
            item.moveTo(SeasonalJournalDraftStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalJournalDraftStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("code-171", "title-549");
        item.setStatus(SeasonalJournalDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalJournalDraftStatus.IDLE), "move");
    }
}
