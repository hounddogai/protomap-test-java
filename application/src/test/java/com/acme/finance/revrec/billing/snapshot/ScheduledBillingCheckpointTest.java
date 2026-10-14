package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBillingCheckpointTest {
    @Test
    void startsInNew() {
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("code-251", "label-756");
        assertEquals(ScheduledBillingCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("code-251", "label-756");
        try {
            item.moveTo(ScheduledBillingCheckpointStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledBillingCheckpointStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("code-251", "label-756");
        item.setStatus(ScheduledBillingCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledBillingCheckpointStatus.NEW), "move");
    }
}
