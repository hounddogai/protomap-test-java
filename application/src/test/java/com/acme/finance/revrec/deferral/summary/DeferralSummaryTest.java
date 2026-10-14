package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralSummaryTest {
    @Test
    void startsInIdle() {
        DeferralSummary item = DeferralSummaries.newDeferralSummary("code-203", "label-633");
        assertEquals(DeferralSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DeferralSummary item = DeferralSummaries.newDeferralSummary("code-203", "label-633");
        try {
            item.moveTo(DeferralSummaryStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralSummaryStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DeferralSummary item = DeferralSummaries.newDeferralSummary("code-203", "label-633");
        item.setStatus(DeferralSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralSummaryStatus.IDLE), "move");
    }
}
