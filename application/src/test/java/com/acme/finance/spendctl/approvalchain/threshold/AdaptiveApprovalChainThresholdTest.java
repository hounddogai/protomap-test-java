package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainThresholdTest {
    @Test
    void startsInPlanned() {
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("code-659", "name-978");
        assertEquals(AdaptiveApprovalChainThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("code-659", "name-978");
        try {
            item.moveTo(AdaptiveApprovalChainThresholdStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveApprovalChainThresholdStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("code-659", "name-978");
        item.setStatus(AdaptiveApprovalChainThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveApprovalChainThresholdStatus.PLANNED), "move");
    }
}
