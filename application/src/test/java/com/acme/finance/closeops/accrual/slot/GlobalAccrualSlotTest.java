package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAccrualSlotTest {
    @Test
    void startsInNew() {
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("code-976", "title-399");
        assertEquals(GlobalAccrualSlotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("code-976", "title-399");
        try {
            item.moveTo(GlobalAccrualSlotStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalAccrualSlotStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("code-976", "title-399");
        item.setStatus(GlobalAccrualSlotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalAccrualSlotStatus.NEW), "move");
    }
}
