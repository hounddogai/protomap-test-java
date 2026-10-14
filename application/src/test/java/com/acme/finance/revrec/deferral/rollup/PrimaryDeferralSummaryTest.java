package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDeferralSummaryTest {
    @Test
    void startsInIdle() {
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("code-433", "label-252");
        assertEquals(PrimaryDeferralSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("code-433", "label-252");
        try {
            item.moveTo(PrimaryDeferralSummaryStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryDeferralSummaryStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("code-433", "label-252");
        item.setStatus(PrimaryDeferralSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryDeferralSummaryStatus.IDLE), "move");
    }
}
