package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDeferralSnapshotTest {
    @Test
    void startsInRequested() {
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("code-415", "name-203");
        assertEquals(TieredDeferralSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("code-415", "name-203");
        try {
            item.moveTo(TieredDeferralSnapshotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredDeferralSnapshotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("code-415", "name-203");
        item.setStatus(TieredDeferralSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredDeferralSnapshotStatus.REQUESTED), "move");
    }
}
