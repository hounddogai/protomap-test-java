package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualSummaryTest {
    @Test
    void startsInNew() {
        AccrualSummary item = AccrualSummaries.newAccrualSummary("code-403", "name-824");
        assertEquals(AccrualSummaryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AccrualSummary item = AccrualSummaries.newAccrualSummary("code-403", "name-824");
        try {
            item.moveTo(AccrualSummaryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualSummaryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AccrualSummary item = AccrualSummaries.newAccrualSummary("code-403", "name-824");
        item.setStatus(AccrualSummaryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualSummaryStatus.NEW), "move");
    }
}
