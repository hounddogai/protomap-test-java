package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRightOfUseSlotTest {
    @Test
    void startsInCreated() {
        RollingRightOfUseSlot item = RollingRightOfUseSlots.newRollingRightOfUseSlot("code-221", "label-599");
        assertEquals(RollingRightOfUseSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingRightOfUseSlot item = RollingRightOfUseSlots.newRollingRightOfUseSlot("code-221", "label-599");
        try {
            item.moveTo(RollingRightOfUseSlotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingRightOfUseSlotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingRightOfUseSlot item = RollingRightOfUseSlots.newRollingRightOfUseSlot("code-221", "label-599");
        item.setStatus(RollingRightOfUseSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingRightOfUseSlotStatus.CREATED), "move");
    }
}
