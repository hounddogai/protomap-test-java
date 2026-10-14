package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseGroupTest {
    @Test
    void startsInIdle() {
        RightOfUseGroup item = RightOfUseGroups.newRightOfUseGroup("code-185", "label-462");
        assertEquals(RightOfUseGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RightOfUseGroup item = RightOfUseGroups.newRightOfUseGroup("code-185", "label-462");
        try {
            item.moveTo(RightOfUseGroupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseGroupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RightOfUseGroup item = RightOfUseGroups.newRightOfUseGroup("code-185", "label-462");
        item.setStatus(RightOfUseGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseGroupStatus.IDLE), "move");
    }
}
