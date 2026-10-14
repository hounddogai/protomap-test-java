package com.acme.finance.fpna.allocation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationEntryTest {
    @Test
    void startsInDraft() {
        AllocationEntry item = AllocationEntries.newAllocationEntry("code-580", "title-403");
        assertEquals(AllocationEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        AllocationEntry item = AllocationEntries.newAllocationEntry("code-580", "title-403");
        try {
            item.moveTo(AllocationEntryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationEntryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AllocationEntry item = AllocationEntries.newAllocationEntry("code-580", "title-403");
        item.setStatus(AllocationEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationEntryStatus.DRAFT), "move");
    }
}
