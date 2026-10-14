package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNavSlotTest {
    @Test
    void startsInIdle() {
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("code-178", "label-581");
        assertEquals(ScheduledNavSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("code-178", "label-581");
        try {
            item.moveTo(ScheduledNavSlotStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledNavSlotStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("code-178", "label-581");
        item.setStatus(ScheduledNavSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledNavSlotStatus.IDLE), "move");
    }
}
