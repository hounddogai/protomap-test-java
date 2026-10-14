package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitWindowTest {
    @Test
    void startsInIdle() {
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("code-535", "label-700");
        assertEquals(WeightedSpendLimitWindowStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("code-535", "label-700");
        try {
            item.moveTo(WeightedSpendLimitWindowStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedSpendLimitWindowStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("code-535", "label-700");
        item.setStatus(WeightedSpendLimitWindowStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedSpendLimitWindowStatus.IDLE), "move");
    }
}
