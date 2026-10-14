package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainSnapshotTest {
    @Test
    void startsInIdle() {
        ApprovalChainSnapshot item = ApprovalChainSnapshots.newApprovalChainSnapshot("code-61", "label-777");
        assertEquals(ApprovalChainSnapshotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ApprovalChainSnapshot item = ApprovalChainSnapshots.newApprovalChainSnapshot("code-61", "label-777");
        try {
            item.moveTo(ApprovalChainSnapshotStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainSnapshotStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ApprovalChainSnapshot item = ApprovalChainSnapshots.newApprovalChainSnapshot("code-61", "label-777");
        item.setStatus(ApprovalChainSnapshotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainSnapshotStatus.IDLE), "move");
    }
}
