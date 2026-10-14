package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardCheckpointTest {
    @Test
    void startsInNew() {
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("code-67", "title-261");
        assertEquals(SeasonalPurchaseCardCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("code-67", "title-261");
        try {
            item.moveTo(SeasonalPurchaseCardCheckpointStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalPurchaseCardCheckpointStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("code-67", "title-261");
        item.setStatus(SeasonalPurchaseCardCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalPurchaseCardCheckpointStatus.NEW), "move");
    }
}
