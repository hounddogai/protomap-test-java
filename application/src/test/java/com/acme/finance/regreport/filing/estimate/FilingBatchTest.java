package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBatchTest {
    @Test
    void startsInRequested() {
        FilingBatch item = FilingBatches.newFilingBatch("code-866", "label-346");
        assertEquals(FilingBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FilingBatch item = FilingBatches.newFilingBatch("code-866", "label-346");
        try {
            item.moveTo(FilingBatchStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingBatchStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FilingBatch item = FilingBatches.newFilingBatch("code-866", "label-346");
        item.setStatus(FilingBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingBatchStatus.REQUESTED), "move");
    }
}
