package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationGroupTest {
    @Test
    void startsInPlanned() {
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-744", "title-270");
        assertEquals(AllocationGroupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-744", "title-270");
        try {
            item.moveTo(AllocationGroupStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationGroupStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-744", "title-270");
        item.setStatus(AllocationGroupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationGroupStatus.PLANNED), "move");
    }
}
