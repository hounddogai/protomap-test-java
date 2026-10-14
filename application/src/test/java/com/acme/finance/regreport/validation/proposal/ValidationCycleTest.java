package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationCycleTest {
    @Test
    void startsInOpen() {
        ValidationCycle item = ValidationCycles.newValidationCycle("code-196", "name-857");
        assertEquals(ValidationCycleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ValidationCycle item = ValidationCycles.newValidationCycle("code-196", "name-857");
        try {
            item.moveTo(ValidationCycleStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationCycleStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ValidationCycle item = ValidationCycles.newValidationCycle("code-196", "name-857");
        item.setStatus(ValidationCycleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationCycleStatus.OPEN), "move");
    }
}
