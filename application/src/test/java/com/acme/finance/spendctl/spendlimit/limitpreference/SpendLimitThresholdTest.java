package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitThresholdTest {
    @Test
    void startsInRequested() {
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("code-643", "label-467");
        assertEquals(SpendLimitThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("code-643", "label-467");
        try {
            item.moveTo(SpendLimitThresholdStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitThresholdStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("code-643", "label-467");
        item.setStatus(SpendLimitThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitThresholdStatus.REQUESTED), "move");
    }
}
