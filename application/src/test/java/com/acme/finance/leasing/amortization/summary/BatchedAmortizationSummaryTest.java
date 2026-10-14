package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAmortizationSummaryTest {
    @Test
    void startsInRequested() {
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("code-410", "label-637");
        assertEquals(BatchedAmortizationSummaryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("code-410", "label-637");
        try {
            item.moveTo(BatchedAmortizationSummaryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAmortizationSummaryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("code-410", "label-637");
        item.setStatus(BatchedAmortizationSummaryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAmortizationSummaryStatus.REQUESTED), "move");
    }
}
