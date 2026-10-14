package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedEliminationVarianceTest {
    @Test
    void startsInPlanned() {
        BatchedEliminationVariance item = BatchedEliminationVariances.newBatchedEliminationVariance("code-993", "name-271");
        assertEquals(BatchedEliminationVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        BatchedEliminationVariance item = BatchedEliminationVariances.newBatchedEliminationVariance("code-993", "name-271");
        try {
            item.moveTo(BatchedEliminationVarianceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedEliminationVarianceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedEliminationVariance item = BatchedEliminationVariances.newBatchedEliminationVariance("code-993", "name-271");
        item.setStatus(BatchedEliminationVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedEliminationVarianceStatus.PLANNED), "move");
    }
}
