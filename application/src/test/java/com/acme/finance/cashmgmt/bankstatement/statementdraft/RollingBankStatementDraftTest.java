package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingBankStatementDraftTest {
    @Test
    void startsInDraft() {
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("code-767", "name-287");
        assertEquals(RollingBankStatementDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("code-767", "name-287");
        try {
            item.moveTo(RollingBankStatementDraftStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingBankStatementDraftStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("code-767", "name-287");
        item.setStatus(RollingBankStatementDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingBankStatementDraftStatus.DRAFT), "move");
    }
}
