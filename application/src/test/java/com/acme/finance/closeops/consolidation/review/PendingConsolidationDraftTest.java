package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingConsolidationDraftTest {
    @Test
    void startsInCreated() {
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("code-395", "label-879");
        assertEquals(PendingConsolidationDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("code-395", "label-879");
        try {
            item.moveTo(PendingConsolidationDraftStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingConsolidationDraftStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("code-395", "label-879");
        item.setStatus(PendingConsolidationDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingConsolidationDraftStatus.CREATED), "move");
    }
}
