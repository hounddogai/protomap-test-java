package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictReconciliationDraftTest {
    @Test
    void startsInCreated() {
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("code-391", "title-144");
        assertEquals(StrictReconciliationDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("code-391", "title-144");
        try {
            item.moveTo(StrictReconciliationDraftStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictReconciliationDraftStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("code-391", "title-144");
        item.setStatus(StrictReconciliationDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictReconciliationDraftStatus.CREATED), "move");
    }
}
