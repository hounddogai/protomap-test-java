package com.acme.finance.leasing.rightofuse.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseRollupTest {
    @Test
    void startsInIdle() {
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("code-621", "label-108");
        assertEquals(RightOfUseRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("code-621", "label-108");
        try {
            item.moveTo(RightOfUseRollupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseRollupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("code-621", "label-108");
        item.setStatus(RightOfUseRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseRollupStatus.IDLE), "move");
    }
}
