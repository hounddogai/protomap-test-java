package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationDraftTest {
    @Test
    void startsInDraft() {
        AllocationDraft item = AllocationDrafts.newAllocationDraft("code-577", "label-466");
        assertEquals(AllocationDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        AllocationDraft item = AllocationDrafts.newAllocationDraft("code-577", "label-466");
        try {
            item.moveTo(AllocationDraftStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationDraftStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AllocationDraft item = AllocationDrafts.newAllocationDraft("code-577", "label-466");
        item.setStatus(AllocationDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationDraftStatus.DRAFT), "move");
    }
}
