package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDistributionCheckpointTest {
    @Test
    void startsInPlanned() {
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("code-679", "title-471");
        assertEquals(AdaptiveDistributionCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("code-679", "title-471");
        try {
            item.moveTo(AdaptiveDistributionCheckpointStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveDistributionCheckpointStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("code-679", "title-471");
        item.setStatus(AdaptiveDistributionCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveDistributionCheckpointStatus.PLANNED), "move");
    }
}
