package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationDraftTest {
    @Test
    void startsInRequested() {
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("code-23", "title-965");
        assertEquals(CappedAllocationDraftStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("code-23", "title-965");
        try {
            item.moveTo(CappedAllocationDraftStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedAllocationDraftStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("code-23", "title-965");
        item.setStatus(CappedAllocationDraftStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedAllocationDraftStatus.REQUESTED), "move");
    }
}
