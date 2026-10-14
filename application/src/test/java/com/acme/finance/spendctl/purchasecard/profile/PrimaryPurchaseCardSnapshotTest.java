package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryPurchaseCardSnapshotTest {
    @Test
    void startsInProposed() {
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("code-462", "name-265");
        assertEquals(PrimaryPurchaseCardSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("code-462", "name-265");
        try {
            item.moveTo(PrimaryPurchaseCardSnapshotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryPurchaseCardSnapshotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("code-462", "name-265");
        item.setStatus(PrimaryPurchaseCardSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryPurchaseCardSnapshotStatus.PROPOSED), "move");
    }
}
