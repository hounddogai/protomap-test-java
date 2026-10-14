package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDistributionSummaryTest {
    @Test
    void startsInProposed() {
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("code-5", "label-657");
        assertEquals(StrictDistributionSummaryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("code-5", "label-657");
        try {
            item.moveTo(StrictDistributionSummaryStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictDistributionSummaryStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("code-5", "label-657");
        item.setStatus(StrictDistributionSummaryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictDistributionSummaryStatus.PROPOSED), "move");
    }
}
