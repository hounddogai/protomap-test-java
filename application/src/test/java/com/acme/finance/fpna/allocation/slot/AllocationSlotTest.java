package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationSlotTest {
    @Test
    void startsInOpen() {
        AllocationSlot item = AllocationSlots.newAllocationSlot("code-7", "name-686");
        assertEquals(AllocationSlotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AllocationSlot item = AllocationSlots.newAllocationSlot("code-7", "name-686");
        try {
            item.moveTo(AllocationSlotStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationSlotStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AllocationSlot item = AllocationSlots.newAllocationSlot("code-7", "name-686");
        item.setStatus(AllocationSlotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationSlotStatus.OPEN), "move");
    }
}
