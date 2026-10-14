package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAllocationSummaryTest {
    @Test
    void startsInProposed() {
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("code-548", "label-310");
        assertEquals(RollingAllocationSummaryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("code-548", "label-310");
        try {
            item.moveTo(RollingAllocationSummaryStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingAllocationSummaryStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("code-548", "label-310");
        item.setStatus(RollingAllocationSummaryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingAllocationSummaryStatus.PROPOSED), "move");
    }
}
