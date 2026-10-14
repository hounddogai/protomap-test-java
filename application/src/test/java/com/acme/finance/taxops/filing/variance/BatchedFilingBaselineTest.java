package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedFilingBaselineTest {
    @Test
    void startsInOpen() {
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("code-727", "name-542");
        assertEquals(BatchedFilingBaselineStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("code-727", "name-542");
        try {
            item.moveTo(BatchedFilingBaselineStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedFilingBaselineStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("code-727", "name-542");
        item.setStatus(BatchedFilingBaselineStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedFilingBaselineStatus.OPEN), "move");
    }
}
