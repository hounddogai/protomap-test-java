package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateTest {
    @Test
    void startsInDraft() {
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("code-187", "label-277");
        assertEquals(BatchedWithholdingEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("code-187", "label-277");
        try {
            item.moveTo(BatchedWithholdingEstimateStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedWithholdingEstimateStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("code-187", "label-277");
        item.setStatus(BatchedWithholdingEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedWithholdingEstimateStatus.DRAFT), "move");
    }
}
