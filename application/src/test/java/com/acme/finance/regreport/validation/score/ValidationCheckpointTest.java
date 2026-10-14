package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationCheckpointTest {
    @Test
    void startsInProposed() {
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("code-216", "label-443");
        assertEquals(ValidationCheckpointStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("code-216", "label-443");
        try {
            item.moveTo(ValidationCheckpointStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationCheckpointStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("code-216", "label-443");
        item.setStatus(ValidationCheckpointStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationCheckpointStatus.PROPOSED), "move");
    }
}
