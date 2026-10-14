package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseBundleTest {
    @Test
    void startsInIdle() {
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("code-403", "label-683");
        assertEquals(PeriodCloseBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("code-403", "label-683");
        try {
            item.moveTo(PeriodCloseBundleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseBundleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("code-403", "label-683");
        item.setStatus(PeriodCloseBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseBundleStatus.IDLE), "move");
    }
}
