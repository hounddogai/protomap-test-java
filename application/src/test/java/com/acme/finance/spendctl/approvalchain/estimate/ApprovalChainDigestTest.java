package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainDigestTest {
    @Test
    void startsInPlanned() {
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("code-707", "label-445");
        assertEquals(ApprovalChainDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("code-707", "label-445");
        try {
            item.moveTo(ApprovalChainDigestStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainDigestStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("code-707", "label-445");
        item.setStatus(ApprovalChainDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainDigestStatus.PLANNED), "move");
    }
}
