package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainSnapshotTest {
    @Test
    void startsInProposed() {
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("code-4", "name-409");
        assertEquals(WeightedApprovalChainSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("code-4", "name-409");
        try {
            item.moveTo(WeightedApprovalChainSnapshotStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedApprovalChainSnapshotStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("code-4", "name-409");
        item.setStatus(WeightedApprovalChainSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedApprovalChainSnapshotStatus.PROPOSED), "move");
    }
}
