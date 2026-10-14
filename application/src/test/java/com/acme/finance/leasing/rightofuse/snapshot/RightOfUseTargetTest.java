package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseTargetTest {
    @Test
    void startsInRequested() {
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("code-314", "name-372");
        assertEquals(RightOfUseTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("code-314", "name-372");
        try {
            item.moveTo(RightOfUseTargetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseTargetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("code-314", "name-372");
        item.setStatus(RightOfUseTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseTargetStatus.REQUESTED), "move");
    }
}
