package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalConsolidationDraftTest {
    @Test
    void startsInPlanned() {
        GlobalConsolidationDraft item = GlobalConsolidationDrafts.newGlobalConsolidationDraft("code-175", "title-844");
        assertEquals(GlobalConsolidationDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        GlobalConsolidationDraft item = GlobalConsolidationDrafts.newGlobalConsolidationDraft("code-175", "title-844");
        try {
            item.moveTo(GlobalConsolidationDraftStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalConsolidationDraftStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalConsolidationDraft item = GlobalConsolidationDrafts.newGlobalConsolidationDraft("code-175", "title-844");
        item.setStatus(GlobalConsolidationDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalConsolidationDraftStatus.PLANNED), "move");
    }
}
