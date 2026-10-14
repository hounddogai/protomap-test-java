package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCashPositionSnapshotTest {
    @Test
    void startsInIdle() {
        GlobalCashPositionSnapshot item = GlobalCashPositionSnapshots.newGlobalCashPositionSnapshot("code-938", "name-934");
        assertEquals(GlobalCashPositionSnapshotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        GlobalCashPositionSnapshot item = GlobalCashPositionSnapshots.newGlobalCashPositionSnapshot("code-938", "name-934");
        try {
            item.moveTo(GlobalCashPositionSnapshotStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCashPositionSnapshotStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalCashPositionSnapshot item = GlobalCashPositionSnapshots.newGlobalCashPositionSnapshot("code-938", "name-934");
        item.setStatus(GlobalCashPositionSnapshotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCashPositionSnapshotStatus.IDLE), "move");
    }
}
