package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotCheckpointTest {
    @Test
    void startsInRequested() {
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("code-368", "title-198");
        assertEquals(ScheduledTaxLotCheckpointStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("code-368", "title-198");
        try {
            item.moveTo(ScheduledTaxLotCheckpointStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledTaxLotCheckpointStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("code-368", "title-198");
        item.setStatus(ScheduledTaxLotCheckpointStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledTaxLotCheckpointStatus.REQUESTED), "move");
    }
}
