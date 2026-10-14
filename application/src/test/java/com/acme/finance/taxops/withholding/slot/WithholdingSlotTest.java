package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingSlotTest {
    @Test
    void startsInRequested() {
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("code-636", "name-544");
        assertEquals(WithholdingSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("code-636", "name-544");
        try {
            item.moveTo(WithholdingSlotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingSlotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("code-636", "name-544");
        item.setStatus(WithholdingSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingSlotStatus.REQUESTED), "move");
    }
}
