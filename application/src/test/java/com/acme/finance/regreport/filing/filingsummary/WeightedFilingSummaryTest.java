package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedFilingSummaryTest {
    @Test
    void startsInOpen() {
        WeightedFilingSummary item = WeightedFilingSummaries.newWeightedFilingSummary("code-457", "title-505");
        assertEquals(WeightedFilingSummaryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        WeightedFilingSummary item = WeightedFilingSummaries.newWeightedFilingSummary("code-457", "title-505");
        try {
            item.moveTo(WeightedFilingSummaryStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedFilingSummaryStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedFilingSummary item = WeightedFilingSummaries.newWeightedFilingSummary("code-457", "title-505");
        item.setStatus(WeightedFilingSummaryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedFilingSummaryStatus.OPEN), "move");
    }
}
