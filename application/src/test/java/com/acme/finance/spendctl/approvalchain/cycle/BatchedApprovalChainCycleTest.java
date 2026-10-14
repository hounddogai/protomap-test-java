package com.acme.finance.spendctl.approvalchain.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainCycleTest {
    @Test
    void startsInProposed() {
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("code-305", "name-999");
        assertEquals(BatchedApprovalChainCycleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("code-305", "name-999");
        try {
            item.moveTo(BatchedApprovalChainCycleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedApprovalChainCycleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("code-305", "name-999");
        item.setStatus(BatchedApprovalChainCycleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedApprovalChainCycleStatus.PROPOSED), "move");
    }
}
