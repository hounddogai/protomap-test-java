package com.acme.finance.investor.commitment.commitmenttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCommitmentTargetTest {
    @Test
    void startsInNew() {
        BatchedCommitmentTarget item = BatchedCommitmentTargets.newBatchedCommitmentTarget("code-259", "title-468");
        assertEquals(BatchedCommitmentTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        BatchedCommitmentTarget item = BatchedCommitmentTargets.newBatchedCommitmentTarget("code-259", "title-468");
        try {
            item.moveTo(BatchedCommitmentTargetStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCommitmentTargetStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedCommitmentTarget item = BatchedCommitmentTargets.newBatchedCommitmentTarget("code-259", "title-468");
        item.setStatus(BatchedCommitmentTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCommitmentTargetStatus.NEW), "move");
    }
}
