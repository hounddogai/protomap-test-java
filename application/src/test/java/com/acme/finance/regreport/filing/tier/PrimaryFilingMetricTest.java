package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryFilingMetricTest {
    @Test
    void startsInOpen() {
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("code-787", "title-448");
        assertEquals(PrimaryFilingMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("code-787", "title-448");
        try {
            item.moveTo(PrimaryFilingMetricStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryFilingMetricStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("code-787", "title-448");
        item.setStatus(PrimaryFilingMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryFilingMetricStatus.OPEN), "move");
    }
}
