package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCovenantTargetTest {
    @Test
    void startsInProposed() {
        BatchedCovenantTarget item = BatchedCovenantTargets.newBatchedCovenantTarget("code-523", "label-892");
        assertEquals(BatchedCovenantTargetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BatchedCovenantTarget item = BatchedCovenantTargets.newBatchedCovenantTarget("code-523", "label-892");
        try {
            item.moveTo(BatchedCovenantTargetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCovenantTargetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedCovenantTarget item = BatchedCovenantTargets.newBatchedCovenantTarget("code-523", "label-892");
        item.setStatus(BatchedCovenantTargetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCovenantTargetStatus.PROPOSED), "move");
    }
}
