package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictJournalPreferenceTest {
    @Test
    void startsInDraft() {
        StrictJournalPreference item = StrictJournalPreferences.newStrictJournalPreference("code-28", "title-707");
        assertEquals(StrictJournalPreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        StrictJournalPreference item = StrictJournalPreferences.newStrictJournalPreference("code-28", "title-707");
        try {
            item.moveTo(StrictJournalPreferenceStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictJournalPreferenceStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictJournalPreference item = StrictJournalPreferences.newStrictJournalPreference("code-28", "title-707");
        item.setStatus(StrictJournalPreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictJournalPreferenceStatus.DRAFT), "move");
    }
}
