package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainTierTest {
    @Test
    void startsInNew() {
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("code-944", "title-651");
        assertEquals(ApprovalChainTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("code-944", "title-651");
        try {
            item.moveTo(ApprovalChainTierStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainTierStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("code-944", "title-651");
        item.setStatus(ApprovalChainTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainTierStatus.NEW), "move");
    }
}
