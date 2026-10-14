package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainCheckpointTest {
    @Test
    void startsInCreated() {
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("code-791", "name-166");
        assertEquals(ApprovalChainCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("code-791", "name-166");
        try {
            item.moveTo(ApprovalChainCheckpointStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainCheckpointStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("code-791", "name-166");
        item.setStatus(ApprovalChainCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainCheckpointStatus.CREATED), "move");
    }
}
