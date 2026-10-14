package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAccrualSummaryTest {
    @Test
    void startsInIdle() {
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("code-319", "title-206");
        assertEquals(StrictAccrualSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("code-319", "title-206");
        try {
            item.moveTo(StrictAccrualSummaryStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAccrualSummaryStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("code-319", "title-206");
        item.setStatus(StrictAccrualSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAccrualSummaryStatus.IDLE), "move");
    }
}
