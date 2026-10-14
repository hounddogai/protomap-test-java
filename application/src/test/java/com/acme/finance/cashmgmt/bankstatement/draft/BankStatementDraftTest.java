package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementDraftTest {
    @Test
    void startsInIdle() {
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("code-316", "title-559");
        assertEquals(BankStatementDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("code-316", "title-559");
        try {
            item.moveTo(BankStatementDraftStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementDraftStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("code-316", "title-559");
        item.setStatus(BankStatementDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementDraftStatus.IDLE), "move");
    }
}
