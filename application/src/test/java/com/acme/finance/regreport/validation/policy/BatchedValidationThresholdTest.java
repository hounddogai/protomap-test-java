package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedValidationThresholdTest {
    @Test
    void startsInDraft() {
        BatchedValidationThreshold item = BatchedValidationThresholds.newBatchedValidationThreshold("code-243", "title-488");
        assertEquals(BatchedValidationThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        BatchedValidationThreshold item = BatchedValidationThresholds.newBatchedValidationThreshold("code-243", "title-488");
        try {
            item.moveTo(BatchedValidationThresholdStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedValidationThresholdStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedValidationThreshold item = BatchedValidationThresholds.newBatchedValidationThreshold("code-243", "title-488");
        item.setStatus(BatchedValidationThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedValidationThresholdStatus.DRAFT), "move");
    }
}
