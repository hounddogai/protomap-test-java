package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotTest {
    @Test
    void startsInIdle() {
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("code-760", "name-782");
        assertEquals(GlobalCapitalCallSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("code-760", "name-782");
        try {
            item.moveTo(GlobalCapitalCallSlotStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCapitalCallSlotStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("code-760", "name-782");
        item.setStatus(GlobalCapitalCallSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCapitalCallSlotStatus.IDLE), "move");
    }
}
