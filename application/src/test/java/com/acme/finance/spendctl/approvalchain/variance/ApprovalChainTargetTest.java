package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainTargetTest {
    @Test
    void startsInRequested() {
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("code-155", "name-929");
        assertEquals(ApprovalChainTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("code-155", "name-929");
        try {
            item.moveTo(ApprovalChainTargetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainTargetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("code-155", "name-929");
        item.setStatus(ApprovalChainTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainTargetStatus.REQUESTED), "move");
    }
}
