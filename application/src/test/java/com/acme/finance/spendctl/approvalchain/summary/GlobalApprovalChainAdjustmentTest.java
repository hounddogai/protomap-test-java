package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainAdjustmentTest {
    @Test
    void startsInIdle() {
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("code-434", "name-791");
        assertEquals(GlobalApprovalChainAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("code-434", "name-791");
        try {
            item.moveTo(GlobalApprovalChainAdjustmentStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalApprovalChainAdjustmentStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("code-434", "name-791");
        item.setStatus(GlobalApprovalChainAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalApprovalChainAdjustmentStatus.IDLE), "move");
    }
}
