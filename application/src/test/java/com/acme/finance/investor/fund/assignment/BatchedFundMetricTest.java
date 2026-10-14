package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedFundMetricTest {
    @Test
    void startsInOpen() {
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("code-667", "name-338");
        assertEquals(BatchedFundMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("code-667", "name-338");
        try {
            item.moveTo(BatchedFundMetricStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedFundMetricStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("code-667", "name-338");
        item.setStatus(BatchedFundMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedFundMetricStatus.OPEN), "move");
    }
}
