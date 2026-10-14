package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseSlotTest {
    @Test
    void startsInOpen() {
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("code-345", "name-478");
        assertEquals(RightOfUseSlotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("code-345", "name-478");
        try {
            item.moveTo(RightOfUseSlotStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseSlotStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("code-345", "name-478");
        item.setStatus(RightOfUseSlotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseSlotStatus.OPEN), "move");
    }
}
