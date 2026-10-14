package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionDraftTest {
    @Test
    void startsInNew() {
        CashPositionDraft item = CashPositionDrafts.newCashPositionDraft("code-430", "title-998");
        assertEquals(CashPositionDraftStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        CashPositionDraft item = CashPositionDrafts.newCashPositionDraft("code-430", "title-998");
        try {
            item.moveTo(CashPositionDraftStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionDraftStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CashPositionDraft item = CashPositionDrafts.newCashPositionDraft("code-430", "title-998");
        item.setStatus(CashPositionDraftStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionDraftStatus.NEW), "move");
    }
}
