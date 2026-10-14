package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainThresholdTest {
    @Test
    void startsInIdle() {
        ApprovalChainThreshold item = ApprovalChainThresholds.newApprovalChainThreshold("code-211", "label-203");
        assertEquals(ApprovalChainThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ApprovalChainThreshold item = ApprovalChainThresholds.newApprovalChainThreshold("code-211", "label-203");
        try {
            item.moveTo(ApprovalChainThresholdStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainThresholdStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ApprovalChainThreshold item = ApprovalChainThresholds.newApprovalChainThreshold("code-211", "label-203");
        item.setStatus(ApprovalChainThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainThresholdStatus.IDLE), "move");
    }
}
