package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReconciliationDraftTest {
    @Test
    void startsInOpen() {
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("code-619", "label-441");
        assertEquals(FallbackReconciliationDraftStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("code-619", "label-441");
        try {
            item.moveTo(FallbackReconciliationDraftStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackReconciliationDraftStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("code-619", "label-441");
        item.setStatus(FallbackReconciliationDraftStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackReconciliationDraftStatus.OPEN), "move");
    }
}
