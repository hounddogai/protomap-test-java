package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSlotTest {
    @Test
    void startsInIdle() {
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("code-238", "label-526");
        assertEquals(DefaultStatutoryReturnSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("code-238", "label-526");
        try {
            item.moveTo(DefaultStatutoryReturnSlotStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultStatutoryReturnSlotStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("code-238", "label-526");
        item.setStatus(DefaultStatutoryReturnSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultStatutoryReturnSlotStatus.IDLE), "move");
    }
}
