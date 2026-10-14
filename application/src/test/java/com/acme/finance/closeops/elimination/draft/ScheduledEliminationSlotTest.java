package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledEliminationSlotTest {
    @Test
    void startsInDraft() {
        ScheduledEliminationSlot item = ScheduledEliminationSlots.newScheduledEliminationSlot("code-304", "label-165");
        assertEquals(ScheduledEliminationSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ScheduledEliminationSlot item = ScheduledEliminationSlots.newScheduledEliminationSlot("code-304", "label-165");
        try {
            item.moveTo(ScheduledEliminationSlotStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledEliminationSlotStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScheduledEliminationSlot item = ScheduledEliminationSlots.newScheduledEliminationSlot("code-304", "label-165");
        item.setStatus(ScheduledEliminationSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledEliminationSlotStatus.DRAFT), "move");
    }
}
