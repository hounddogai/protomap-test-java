package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAllocationSlotTest {
    @Test
    void startsInProposed() {
        PrimaryAllocationSlot item = PrimaryAllocationSlots.newPrimaryAllocationSlot("code-301", "title-292");
        assertEquals(PrimaryAllocationSlotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        PrimaryAllocationSlot item = PrimaryAllocationSlots.newPrimaryAllocationSlot("code-301", "title-292");
        try {
            item.moveTo(PrimaryAllocationSlotStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryAllocationSlotStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimaryAllocationSlot item = PrimaryAllocationSlots.newPrimaryAllocationSlot("code-301", "title-292");
        item.setStatus(PrimaryAllocationSlotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryAllocationSlotStatus.PROPOSED), "move");
    }
}
