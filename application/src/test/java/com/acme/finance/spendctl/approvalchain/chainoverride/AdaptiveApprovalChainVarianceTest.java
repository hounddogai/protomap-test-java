package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainVarianceTest {
    @Test
    void startsInDraft() {
        AdaptiveApprovalChainVariance item = AdaptiveApprovalChainVariances.newAdaptiveApprovalChainVariance("code-566", "label-241");
        assertEquals(AdaptiveApprovalChainVarianceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        AdaptiveApprovalChainVariance item = AdaptiveApprovalChainVariances.newAdaptiveApprovalChainVariance("code-566", "label-241");
        try {
            item.moveTo(AdaptiveApprovalChainVarianceStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveApprovalChainVarianceStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveApprovalChainVariance item = AdaptiveApprovalChainVariances.newAdaptiveApprovalChainVariance("code-566", "label-241");
        item.setStatus(AdaptiveApprovalChainVarianceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveApprovalChainVarianceStatus.DRAFT), "move");
    }
}
