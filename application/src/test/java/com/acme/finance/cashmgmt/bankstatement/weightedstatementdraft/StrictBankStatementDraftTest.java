package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBankStatementDraftTest {
    @Test
    void startsInPlanned() {
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("code-335", "name-728");
        assertEquals(StrictBankStatementDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("code-335", "name-728");
        try {
            item.moveTo(StrictBankStatementDraftStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictBankStatementDraftStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("code-335", "name-728");
        item.setStatus(StrictBankStatementDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictBankStatementDraftStatus.PLANNED), "move");
    }
}
