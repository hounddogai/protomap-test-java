package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitEstimateTest {
    @Test
    void startsInIdle() {
        SpendLimitEstimate item = SpendLimitEstimates.newSpendLimitEstimate("code-176", "label-869");
        assertEquals(SpendLimitEstimateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        SpendLimitEstimate item = SpendLimitEstimates.newSpendLimitEstimate("code-176", "label-869");
        try {
            item.moveTo(SpendLimitEstimateStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitEstimateStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SpendLimitEstimate item = SpendLimitEstimates.newSpendLimitEstimate("code-176", "label-869");
        item.setStatus(SpendLimitEstimateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitEstimateStatus.IDLE), "move");
    }
}
