package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainOverrideTest {
    @Test
    void startsInNew() {
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("code-859", "name-422");
        assertEquals(ApprovalChainOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("code-859", "name-422");
        try {
            item.moveTo(ApprovalChainOverrideStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainOverrideStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("code-859", "name-422");
        item.setStatus(ApprovalChainOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainOverrideStatus.NEW), "move");
    }
}
