package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralSnapshotTest {
    @Test
    void startsInProposed() {
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("code-859", "title-383");
        assertEquals(DeferralSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("code-859", "title-383");
        try {
            item.moveTo(DeferralSnapshotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralSnapshotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("code-859", "title-383");
        item.setStatus(DeferralSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralSnapshotStatus.PROPOSED), "move");
    }
}
