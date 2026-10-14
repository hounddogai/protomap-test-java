package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBankStatementDraftTest {
    @Test
    void startsInNew() {
        ManualBankStatementDraft item = ManualBankStatementDrafts.newManualBankStatementDraft("code-338", "title-419");
        assertEquals(ManualBankStatementDraftStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ManualBankStatementDraft item = ManualBankStatementDrafts.newManualBankStatementDraft("code-338", "title-419");
        try {
            item.moveTo(ManualBankStatementDraftStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualBankStatementDraftStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualBankStatementDraft item = ManualBankStatementDrafts.newManualBankStatementDraft("code-338", "title-419");
        item.setStatus(ManualBankStatementDraftStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualBankStatementDraftStatus.NEW), "move");
    }
}
