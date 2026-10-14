package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalDraftTest {
    @Test
    void startsInDraft() {
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("code-944", "title-908");
        assertEquals(RegionalJournalDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("code-944", "title-908");
        try {
            item.moveTo(RegionalJournalDraftStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalJournalDraftStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("code-944", "title-908");
        item.setStatus(RegionalJournalDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalJournalDraftStatus.DRAFT), "move");
    }
}
