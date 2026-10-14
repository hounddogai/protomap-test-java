package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedBillingSnapshotTest {
    @Test
    void startsInIdle() {
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("code-495", "title-537");
        assertEquals(CappedBillingSnapshotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("code-495", "title-537");
        try {
            item.moveTo(CappedBillingSnapshotStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedBillingSnapshotStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("code-495", "title-537");
        item.setStatus(CappedBillingSnapshotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedBillingSnapshotStatus.IDLE), "move");
    }
}
