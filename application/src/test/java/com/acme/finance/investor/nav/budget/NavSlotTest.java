package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavSlotTest {
    @Test
    void startsInRequested() {
        NavSlot item = NavSlots.newNavSlot("code-121", "title-219");
        assertEquals(NavSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        NavSlot item = NavSlots.newNavSlot("code-121", "title-219");
        try {
            item.moveTo(NavSlotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavSlotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NavSlot item = NavSlots.newNavSlot("code-121", "title-219");
        item.setStatus(NavSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavSlotStatus.REQUESTED), "move");
    }
}
