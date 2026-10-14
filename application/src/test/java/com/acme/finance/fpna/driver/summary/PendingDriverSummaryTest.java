package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDriverSummaryTest {
    @Test
    void startsInOpen() {
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("code-530", "name-693");
        assertEquals(PendingDriverSummaryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("code-530", "name-693");
        try {
            item.moveTo(PendingDriverSummaryStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingDriverSummaryStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("code-530", "name-693");
        item.setStatus(PendingDriverSummaryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingDriverSummaryStatus.OPEN), "move");
    }
}
