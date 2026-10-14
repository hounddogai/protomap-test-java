package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowTest {
    @Test
    void startsInNew() {
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("code-723", "name-250");
        assertEquals(LegacySpendLimitWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("code-723", "name-250");
        try {
            item.moveTo(LegacySpendLimitWindowStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacySpendLimitWindowStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("code-723", "name-250");
        item.setStatus(LegacySpendLimitWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacySpendLimitWindowStatus.NEW), "move");
    }
}
