package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentTest {
    @Test
    void startsInPlanned() {
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("code-147", "title-707");
        assertEquals(ApprovalChainAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("code-147", "title-707");
        try {
            item.moveTo(ApprovalChainAdjustmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainAdjustmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("code-147", "title-707");
        item.setStatus(ApprovalChainAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainAdjustmentStatus.PLANNED), "move");
    }
}
