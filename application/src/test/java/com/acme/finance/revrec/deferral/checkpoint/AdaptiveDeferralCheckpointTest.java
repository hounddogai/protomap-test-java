package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointTest {
    @Test
    void startsInCreated() {
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("code-64", "title-132");
        assertEquals(AdaptiveDeferralCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("code-64", "title-132");
        try {
            item.moveTo(AdaptiveDeferralCheckpointStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveDeferralCheckpointStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("code-64", "title-132");
        item.setStatus(AdaptiveDeferralCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveDeferralCheckpointStatus.CREATED), "move");
    }
}
