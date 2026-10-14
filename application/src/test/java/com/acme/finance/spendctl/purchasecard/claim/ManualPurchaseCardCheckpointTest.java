package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardCheckpointTest {
    @Test
    void startsInCreated() {
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("code-267", "title-897");
        assertEquals(ManualPurchaseCardCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("code-267", "title-897");
        try {
            item.moveTo(ManualPurchaseCardCheckpointStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPurchaseCardCheckpointStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("code-267", "title-897");
        item.setStatus(ManualPurchaseCardCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPurchaseCardCheckpointStatus.CREATED), "move");
    }
}
