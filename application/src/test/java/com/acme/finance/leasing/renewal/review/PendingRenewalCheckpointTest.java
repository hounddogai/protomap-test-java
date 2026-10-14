package com.acme.finance.leasing.renewal.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRenewalCheckpointTest {
    @Test
    void startsInNew() {
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("code-431", "name-786");
        assertEquals(PendingRenewalCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("code-431", "name-786");
        try {
            item.moveTo(PendingRenewalCheckpointStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingRenewalCheckpointStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("code-431", "name-786");
        item.setStatus(PendingRenewalCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingRenewalCheckpointStatus.NEW), "move");
    }
}
