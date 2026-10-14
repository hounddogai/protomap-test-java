package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainOverrideTest {
    @Test
    void startsInCreated() {
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("code-34", "title-861");
        assertEquals(BatchedApprovalChainOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("code-34", "title-861");
        try {
            item.moveTo(BatchedApprovalChainOverrideStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedApprovalChainOverrideStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("code-34", "title-861");
        item.setStatus(BatchedApprovalChainOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedApprovalChainOverrideStatus.CREATED), "move");
    }
}
