package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseBundleTest {
    @Test
    void startsInIdle() {
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("code-781", "name-305");
        assertEquals(RightOfUseBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("code-781", "name-305");
        try {
            item.moveTo(RightOfUseBundleStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseBundleStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("code-781", "name-305");
        item.setStatus(RightOfUseBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseBundleStatus.IDLE), "move");
    }
}
