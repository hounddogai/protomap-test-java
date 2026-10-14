package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRemeasurementCheckpointTest {
    @Test
    void startsInOpen() {
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("code-513", "label-108");
        assertEquals(CappedRemeasurementCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("code-513", "label-108");
        try {
            item.moveTo(CappedRemeasurementCheckpointStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedRemeasurementCheckpointStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("code-513", "label-108");
        item.setStatus(CappedRemeasurementCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedRemeasurementCheckpointStatus.OPEN), "move");
    }
}
