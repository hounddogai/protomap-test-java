package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationBatchTest {
    @Test
    void startsInPlanned() {
        ValidationBatch item = ValidationBatches.newValidationBatch("code-540", "label-80");
        assertEquals(ValidationBatchStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ValidationBatch item = ValidationBatches.newValidationBatch("code-540", "label-80");
        try {
            item.moveTo(ValidationBatchStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationBatchStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ValidationBatch item = ValidationBatches.newValidationBatch("code-540", "label-80");
        item.setStatus(ValidationBatchStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationBatchStatus.PLANNED), "move");
    }
}
