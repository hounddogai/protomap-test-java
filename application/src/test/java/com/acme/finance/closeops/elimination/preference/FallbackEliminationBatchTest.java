package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackEliminationBatchTest {
    @Test
    void startsInDraft() {
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("code-707", "title-206");
        assertEquals(FallbackEliminationBatchStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("code-707", "title-206");
        try {
            item.moveTo(FallbackEliminationBatchStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackEliminationBatchStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("code-707", "title-206");
        item.setStatus(FallbackEliminationBatchStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackEliminationBatchStatus.DRAFT), "move");
    }
}
