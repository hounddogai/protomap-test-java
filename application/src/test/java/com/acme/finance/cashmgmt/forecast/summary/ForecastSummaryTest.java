package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastSummaryTest {
    @Test
    void startsInOpen() {
        ForecastSummary item = ForecastSummaries.newForecastSummary("code-608", "title-476");
        assertEquals(ForecastSummaryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ForecastSummary item = ForecastSummaries.newForecastSummary("code-608", "title-476");
        try {
            item.moveTo(ForecastSummaryStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastSummaryStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ForecastSummary item = ForecastSummaries.newForecastSummary("code-608", "title-476");
        item.setStatus(ForecastSummaryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastSummaryStatus.OPEN), "move");
    }
}
