package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedWithholdingThresholdTest {
    @Test
    void startsInDraft() {
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("code-907", "title-825");
        assertEquals(BatchedWithholdingThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("code-907", "title-825");
        try {
            item.moveTo(BatchedWithholdingThresholdStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedWithholdingThresholdStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("code-907", "title-825");
        item.setStatus(BatchedWithholdingThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedWithholdingThresholdStatus.DRAFT), "move");
    }
}
