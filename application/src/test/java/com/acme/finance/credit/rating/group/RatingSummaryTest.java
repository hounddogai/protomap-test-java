package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSummaryTest {
    @Test
    void startsInProposed() {
        RatingSummary item = RatingSummaries.newRatingSummary("code-372", "label-630");
        assertEquals(RatingSummaryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RatingSummary item = RatingSummaries.newRatingSummary("code-372", "label-630");
        try {
            item.moveTo(RatingSummaryStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingSummaryStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RatingSummary item = RatingSummaries.newRatingSummary("code-372", "label-630");
        item.setStatus(RatingSummaryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingSummaryStatus.PROPOSED), "move");
    }
}
