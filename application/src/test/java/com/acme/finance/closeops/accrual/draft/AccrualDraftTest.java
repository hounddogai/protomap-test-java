package com.acme.finance.closeops.accrual.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualDraftTest {
    @Test
    void startsInDraft() {
        AccrualDraft item = AccrualDrafts.newAccrualDraft("code-256", "title-19");
        assertEquals(AccrualDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        AccrualDraft item = AccrualDrafts.newAccrualDraft("code-256", "title-19");
        try {
            item.moveTo(AccrualDraftStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualDraftStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AccrualDraft item = AccrualDrafts.newAccrualDraft("code-256", "title-19");
        item.setStatus(AccrualDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualDraftStatus.DRAFT), "move");
    }
}
