package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseSummaryTest {
    @Test
    void startsInNew() {
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("code-399", "title-819");
        assertEquals(PeriodCloseSummaryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("code-399", "title-819");
        try {
            item.moveTo(PeriodCloseSummaryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseSummaryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("code-399", "title-819");
        item.setStatus(PeriodCloseSummaryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseSummaryStatus.NEW), "move");
    }
}
