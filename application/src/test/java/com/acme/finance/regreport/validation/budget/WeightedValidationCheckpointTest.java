package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedValidationCheckpointTest {
    @Test
    void startsInPlanned() {
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("code-557", "title-495");
        assertEquals(WeightedValidationCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("code-557", "title-495");
        try {
            item.moveTo(WeightedValidationCheckpointStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedValidationCheckpointStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("code-557", "title-495");
        item.setStatus(WeightedValidationCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedValidationCheckpointStatus.PLANNED), "move");
    }
}
