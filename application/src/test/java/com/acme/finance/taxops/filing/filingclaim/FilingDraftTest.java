package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingDraftTest {
    @Test
    void startsInDraft() {
        FilingDraft item = FilingDrafts.newFilingDraft("code-551", "label-123");
        assertEquals(FilingDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        FilingDraft item = FilingDrafts.newFilingDraft("code-551", "label-123");
        try {
            item.moveTo(FilingDraftStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingDraftStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FilingDraft item = FilingDrafts.newFilingDraft("code-551", "label-123");
        item.setStatus(FilingDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingDraftStatus.DRAFT), "move");
    }
}
