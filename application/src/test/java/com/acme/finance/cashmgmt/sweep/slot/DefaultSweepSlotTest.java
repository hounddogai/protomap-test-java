package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSweepSlotTest {
    @Test
    void startsInNew() {
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("code-166", "title-725");
        assertEquals(DefaultSweepSlotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("code-166", "title-725");
        try {
            item.moveTo(DefaultSweepSlotStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultSweepSlotStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("code-166", "title-725");
        item.setStatus(DefaultSweepSlotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultSweepSlotStatus.NEW), "move");
    }
}
