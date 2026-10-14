package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallSlotTest {
    @Test
    void startsInPlanned() {
        CapitalCallSlot item = CapitalCallSlots.newCapitalCallSlot("code-950", "title-768");
        assertEquals(CapitalCallSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        CapitalCallSlot item = CapitalCallSlots.newCapitalCallSlot("code-950", "title-768");
        try {
            item.moveTo(CapitalCallSlotStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallSlotStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CapitalCallSlot item = CapitalCallSlots.newCapitalCallSlot("code-950", "title-768");
        item.setStatus(CapitalCallSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallSlotStatus.PLANNED), "move");
    }
}
