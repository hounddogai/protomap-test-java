package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationDraftTest {
    @Test
    void startsInPlanned() {
        EliminationDraft item = EliminationDrafts.newEliminationDraft("code-703", "title-54");
        assertEquals(EliminationDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        EliminationDraft item = EliminationDrafts.newEliminationDraft("code-703", "title-54");
        try {
            item.moveTo(EliminationDraftStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationDraftStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        EliminationDraft item = EliminationDrafts.newEliminationDraft("code-703", "title-54");
        item.setStatus(EliminationDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationDraftStatus.PLANNED), "move");
    }
}
