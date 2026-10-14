package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardCheckpointTest {
    @Test
    void startsInRequested() {
        ScheduledPurchaseCardCheckpoint item = ScheduledPurchaseCardCheckpoints.newScheduledPurchaseCardCheckpoint("code-793", "label-171");
        assertEquals(ScheduledPurchaseCardCheckpointStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ScheduledPurchaseCardCheckpoint item = ScheduledPurchaseCardCheckpoints.newScheduledPurchaseCardCheckpoint("code-793", "label-171");
        try {
            item.moveTo(ScheduledPurchaseCardCheckpointStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPurchaseCardCheckpointStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledPurchaseCardCheckpoint item = ScheduledPurchaseCardCheckpoints.newScheduledPurchaseCardCheckpoint("code-793", "label-171");
        item.setStatus(ScheduledPurchaseCardCheckpointStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPurchaseCardCheckpointStatus.REQUESTED), "move");
    }
}
