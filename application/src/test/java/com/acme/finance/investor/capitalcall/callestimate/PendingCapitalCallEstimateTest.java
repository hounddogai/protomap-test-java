package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCapitalCallEstimateTest {
    @Test
    void startsInNew() {
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("code-38", "title-169");
        assertEquals(PendingCapitalCallEstimateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("code-38", "title-169");
        try {
            item.moveTo(PendingCapitalCallEstimateStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCapitalCallEstimateStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("code-38", "title-169");
        item.setStatus(PendingCapitalCallEstimateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCapitalCallEstimateStatus.NEW), "move");
    }
}
