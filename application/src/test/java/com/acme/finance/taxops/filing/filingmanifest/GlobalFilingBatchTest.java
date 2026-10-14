package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingBatchTest {
    @Test
    void startsInPlanned() {
        GlobalFilingBatch item = GlobalFilingBatches.newGlobalFilingBatch("code-574", "name-251");
        assertEquals(GlobalFilingBatchStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        GlobalFilingBatch item = GlobalFilingBatches.newGlobalFilingBatch("code-574", "name-251");
        try {
            item.moveTo(GlobalFilingBatchStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalFilingBatchStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalFilingBatch item = GlobalFilingBatches.newGlobalFilingBatch("code-574", "name-251");
        item.setStatus(GlobalFilingBatchStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalFilingBatchStatus.PLANNED), "move");
    }
}
