package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRatingSummaryTest {
    @Test
    void startsInCreated() {
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("code-87", "name-846");
        assertEquals(ScheduledRatingSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("code-87", "name-846");
        try {
            item.moveTo(ScheduledRatingSummaryStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledRatingSummaryStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("code-87", "name-846");
        item.setStatus(ScheduledRatingSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledRatingSummaryStatus.CREATED), "move");
    }
}
