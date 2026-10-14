package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationScoreTest {
    @Test
    void startsInProposed() {
        ValidationScore item = ValidationScores.newValidationScore("code-717", "label-466");
        assertEquals(ValidationScoreStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ValidationScore item = ValidationScores.newValidationScore("code-717", "label-466");
        try {
            item.moveTo(ValidationScoreStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationScoreStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ValidationScore item = ValidationScores.newValidationScore("code-717", "label-466");
        item.setStatus(ValidationScoreStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationScoreStatus.PROPOSED), "move");
    }
}
