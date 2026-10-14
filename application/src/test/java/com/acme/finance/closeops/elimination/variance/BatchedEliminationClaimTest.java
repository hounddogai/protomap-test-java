package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedEliminationClaimTest {
    @Test
    void startsInNew() {
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("code-347", "label-137");
        assertEquals(BatchedEliminationClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("code-347", "label-137");
        try {
            item.moveTo(BatchedEliminationClaimStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedEliminationClaimStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("code-347", "label-137");
        item.setStatus(BatchedEliminationClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedEliminationClaimStatus.NEW), "move");
    }
}
