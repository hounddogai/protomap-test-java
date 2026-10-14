package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionCheckpointTest {
    @Test
    void startsInCreated() {
        DistributionCheckpoint item = DistributionCheckpoints.newDistributionCheckpoint("code-102", "label-436");
        assertEquals(DistributionCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        DistributionCheckpoint item = DistributionCheckpoints.newDistributionCheckpoint("code-102", "label-436");
        try {
            item.moveTo(DistributionCheckpointStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionCheckpointStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DistributionCheckpoint item = DistributionCheckpoints.newDistributionCheckpoint("code-102", "label-436");
        item.setStatus(DistributionCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionCheckpointStatus.CREATED), "move");
    }
}
