package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedEliminationDraftTest {
    @Test
    void startsInRequested() {
        CappedEliminationDraft item = CappedEliminationDrafts.newCappedEliminationDraft("code-482", "title-492");
        assertEquals(CappedEliminationDraftStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CappedEliminationDraft item = CappedEliminationDrafts.newCappedEliminationDraft("code-482", "title-492");
        try {
            item.moveTo(CappedEliminationDraftStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedEliminationDraftStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CappedEliminationDraft item = CappedEliminationDrafts.newCappedEliminationDraft("code-482", "title-492");
        item.setStatus(CappedEliminationDraftStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedEliminationDraftStatus.REQUESTED), "move");
    }
}
