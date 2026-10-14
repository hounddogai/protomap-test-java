package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRightOfUseSlotTest {
    @Test
    void startsInIdle() {
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("code-558", "title-917");
        assertEquals(LenientRightOfUseSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("code-558", "title-917");
        try {
            item.moveTo(LenientRightOfUseSlotStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientRightOfUseSlotStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("code-558", "title-917");
        item.setStatus(LenientRightOfUseSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientRightOfUseSlotStatus.IDLE), "move");
    }
}
