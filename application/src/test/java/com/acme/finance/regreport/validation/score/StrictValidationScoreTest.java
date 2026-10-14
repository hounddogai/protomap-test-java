package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictValidationScoreTest {
    @Test
    void startsInCreated() {
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("code-692", "title-761");
        assertEquals(StrictValidationScoreStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("code-692", "title-761");
        try {
            item.moveTo(StrictValidationScoreStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictValidationScoreStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("code-692", "title-761");
        item.setStatus(StrictValidationScoreStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictValidationScoreStatus.CREATED), "move");
    }
}
