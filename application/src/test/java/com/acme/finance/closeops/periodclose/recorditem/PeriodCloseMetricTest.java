package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseMetricTest {
    @Test
    void startsInOpen() {
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("code-541", "name-194");
        assertEquals(PeriodCloseMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("code-541", "name-194");
        try {
            item.moveTo(PeriodCloseMetricStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseMetricStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("code-541", "name-194");
        item.setStatus(PeriodCloseMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseMetricStatus.OPEN), "move");
    }
}
