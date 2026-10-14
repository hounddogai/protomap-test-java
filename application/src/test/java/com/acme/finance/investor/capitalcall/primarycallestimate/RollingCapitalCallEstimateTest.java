package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingCapitalCallEstimateTest {
    @Test
    void startsInRequested() {
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("code-72", "label-624");
        assertEquals(RollingCapitalCallEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("code-72", "label-624");
        try {
            item.moveTo(RollingCapitalCallEstimateStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingCapitalCallEstimateStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("code-72", "label-624");
        item.setStatus(RollingCapitalCallEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingCapitalCallEstimateStatus.REQUESTED), "move");
    }
}
