package com.acme.finance.cashmgmt.bankstatement.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedBankStatementDraftTest {
    @Test
    void startsInRequested() {
        CappedBankStatementDraft item = CappedBankStatementDrafts.newCappedBankStatementDraft("code-871", "label-74");
        assertEquals(CappedBankStatementDraftStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CappedBankStatementDraft item = CappedBankStatementDrafts.newCappedBankStatementDraft("code-871", "label-74");
        try {
            item.moveTo(CappedBankStatementDraftStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedBankStatementDraftStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CappedBankStatementDraft item = CappedBankStatementDrafts.newCappedBankStatementDraft("code-871", "label-74");
        item.setStatus(CappedBankStatementDraftStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedBankStatementDraftStatus.REQUESTED), "move");
    }
}
