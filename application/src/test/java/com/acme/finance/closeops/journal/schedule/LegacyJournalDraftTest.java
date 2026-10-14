package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyJournalDraftTest {
    @Test
    void startsInOpen() {
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("code-814", "name-715");
        assertEquals(LegacyJournalDraftStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("code-814", "name-715");
        try {
            item.moveTo(LegacyJournalDraftStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyJournalDraftStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("code-814", "name-715");
        item.setStatus(LegacyJournalDraftStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyJournalDraftStatus.OPEN), "move");
    }
}
