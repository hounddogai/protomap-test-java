package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalPreferenceTest {
    @Test
    void startsInDraft() {
        JournalPreference item = JournalPreferences.newJournalPreference("code-246", "label-644");
        assertEquals(JournalPreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        JournalPreference item = JournalPreferences.newJournalPreference("code-246", "label-644");
        try {
            item.moveTo(JournalPreferenceStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalPreferenceStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        JournalPreference item = JournalPreferences.newJournalPreference("code-246", "label-644");
        item.setStatus(JournalPreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalPreferenceStatus.DRAFT), "move");
    }
}
