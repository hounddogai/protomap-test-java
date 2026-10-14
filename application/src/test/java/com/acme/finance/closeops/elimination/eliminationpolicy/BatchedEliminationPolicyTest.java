package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyTest {
    @Test
    void startsInRequested() {
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("code-560", "label-627");
        assertEquals(BatchedEliminationPolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("code-560", "label-627");
        try {
            item.moveTo(BatchedEliminationPolicyStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedEliminationPolicyStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("code-560", "label-627");
        item.setStatus(BatchedEliminationPolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedEliminationPolicyStatus.REQUESTED), "move");
    }
}
