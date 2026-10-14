package com.acme.finance.spendctl.approvalchain.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainClaimTest {
    @Test
    void startsInProposed() {
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("code-790", "label-181");
        assertEquals(ApprovalChainClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("code-790", "label-181");
        try {
            item.moveTo(ApprovalChainClaimStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainClaimStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("code-790", "label-181");
        item.setStatus(ApprovalChainClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainClaimStatus.PROPOSED), "move");
    }
}
