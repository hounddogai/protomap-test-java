package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDeferralCheckpointTest {
    @Test
    void startsInOpen() {
        PendingDeferralCheckpoint item = PendingDeferralCheckpoints.newPendingDeferralCheckpoint("code-464", "name-30");
        assertEquals(PendingDeferralCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PendingDeferralCheckpoint item = PendingDeferralCheckpoints.newPendingDeferralCheckpoint("code-464", "name-30");
        try {
            item.moveTo(PendingDeferralCheckpointStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingDeferralCheckpointStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PendingDeferralCheckpoint item = PendingDeferralCheckpoints.newPendingDeferralCheckpoint("code-464", "name-30");
        item.setStatus(PendingDeferralCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingDeferralCheckpointStatus.OPEN), "move");
    }
}
