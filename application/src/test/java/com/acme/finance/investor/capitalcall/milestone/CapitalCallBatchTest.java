package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallBatchTest {
    @Test
    void startsInOpen() {
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("code-94", "title-177");
        assertEquals(CapitalCallBatchStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("code-94", "title-177");
        try {
            item.moveTo(CapitalCallBatchStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallBatchStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("code-94", "title-177");
        item.setStatus(CapitalCallBatchStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallBatchStatus.OPEN), "move");
    }
}
