package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseSummaryTest {
    @Test
    void startsInNew() {
        StrictPeriodCloseSummary item = StrictPeriodCloseSummaries.newStrictPeriodCloseSummary("code-369", "title-228");
        assertEquals(StrictPeriodCloseSummaryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        StrictPeriodCloseSummary item = StrictPeriodCloseSummaries.newStrictPeriodCloseSummary("code-369", "title-228");
        try {
            item.moveTo(StrictPeriodCloseSummaryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPeriodCloseSummaryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictPeriodCloseSummary item = StrictPeriodCloseSummaries.newStrictPeriodCloseSummary("code-369", "title-228");
        item.setStatus(StrictPeriodCloseSummaryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPeriodCloseSummaryStatus.NEW), "move");
    }
}
