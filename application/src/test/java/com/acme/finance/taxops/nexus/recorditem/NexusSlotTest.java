package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusSlotTest {
    @Test
    void startsInCreated() {
        NexusSlot item = NexusSlots.newNexusSlot("code-826", "title-584");
        assertEquals(NexusSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        NexusSlot item = NexusSlots.newNexusSlot("code-826", "title-584");
        try {
            item.moveTo(NexusSlotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusSlotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        NexusSlot item = NexusSlots.newNexusSlot("code-826", "title-584");
        item.setStatus(NexusSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusSlotStatus.CREATED), "move");
    }
}
