package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainAssignmentTest {
    @Test
    void startsInPlanned() {
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("code-454", "name-292");
        assertEquals(BatchedApprovalChainAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("code-454", "name-292");
        try {
            item.moveTo(BatchedApprovalChainAssignmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedApprovalChainAssignmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("code-454", "name-292");
        item.setStatus(BatchedApprovalChainAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedApprovalChainAssignmentStatus.PLANNED), "move");
    }
}
