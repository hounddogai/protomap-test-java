package com.acme.finance.closeops.elimination.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingEliminationSlotTest {
    @Test
    void startsInRequested() {
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("code-508", "label-201");
        assertEquals(PendingEliminationSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("code-508", "label-201");
        try {
            item.moveTo(PendingEliminationSlotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingEliminationSlotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("code-508", "label-201");
        item.setStatus(PendingEliminationSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingEliminationSlotStatus.REQUESTED), "move");
    }
}
