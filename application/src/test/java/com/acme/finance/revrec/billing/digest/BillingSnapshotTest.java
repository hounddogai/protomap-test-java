package com.acme.finance.revrec.billing.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingSnapshotTest {
    @Test
    void startsInNew() {
        BillingSnapshot item = BillingSnapshots.newBillingSnapshot("code-112", "label-233");
        assertEquals(BillingSnapshotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        BillingSnapshot item = BillingSnapshots.newBillingSnapshot("code-112", "label-233");
        try {
            item.moveTo(BillingSnapshotStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingSnapshotStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BillingSnapshot item = BillingSnapshots.newBillingSnapshot("code-112", "label-233");
        item.setStatus(BillingSnapshotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingSnapshotStatus.NEW), "move");
    }
}
