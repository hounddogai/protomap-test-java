package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitOverrideTest {
    @Test
    void startsInIdle() {
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("code-480", "title-814");
        assertEquals(SpendLimitOverrideStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("code-480", "title-814");
        try {
            item.moveTo(SpendLimitOverrideStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitOverrideStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("code-480", "title-814");
        item.setStatus(SpendLimitOverrideStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitOverrideStatus.IDLE), "move");
    }
}
