package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainClaimTest {
    @Test
    void startsInDraft() {
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("code-127", "title-85");
        assertEquals(WeightedApprovalChainClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("code-127", "title-85");
        try {
            item.moveTo(WeightedApprovalChainClaimStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedApprovalChainClaimStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("code-127", "title-85");
        item.setStatus(WeightedApprovalChainClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedApprovalChainClaimStatus.DRAFT), "move");
    }
}
