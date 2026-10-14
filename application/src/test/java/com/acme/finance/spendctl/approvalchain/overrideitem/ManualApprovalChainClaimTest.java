package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualApprovalChainClaimTest {
    @Test
    void startsInDraft() {
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("code-251", "name-505");
        assertEquals(ManualApprovalChainClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("code-251", "name-505");
        try {
            item.moveTo(ManualApprovalChainClaimStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualApprovalChainClaimStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("code-251", "name-505");
        item.setStatus(ManualApprovalChainClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualApprovalChainClaimStatus.DRAFT), "move");
    }
}
