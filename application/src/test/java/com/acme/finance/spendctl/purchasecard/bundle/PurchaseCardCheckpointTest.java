package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointTest {
    @Test
    void startsInRequested() {
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("code-492", "title-890");
        assertEquals(PurchaseCardCheckpointStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("code-492", "title-890");
        try {
            item.moveTo(PurchaseCardCheckpointStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardCheckpointStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("code-492", "title-890");
        item.setStatus(PurchaseCardCheckpointStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardCheckpointStatus.REQUESTED), "move");
    }
}
