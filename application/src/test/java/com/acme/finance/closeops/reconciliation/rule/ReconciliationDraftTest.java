package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationDraftTest {
    @Test
    void startsInCreated() {
        ReconciliationDraft item = ReconciliationDrafts.newReconciliationDraft("code-201", "label-751");
        assertEquals(ReconciliationDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        ReconciliationDraft item = ReconciliationDrafts.newReconciliationDraft("code-201", "label-751");
        try {
            item.moveTo(ReconciliationDraftStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationDraftStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ReconciliationDraft item = ReconciliationDrafts.newReconciliationDraft("code-201", "label-751");
        item.setStatus(ReconciliationDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationDraftStatus.CREATED), "move");
    }
}
