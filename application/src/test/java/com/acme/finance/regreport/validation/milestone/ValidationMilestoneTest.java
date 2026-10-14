package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMilestoneTest {
    @Test
    void startsInOpen() {
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("code-7", "name-691");
        assertEquals(ValidationMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("code-7", "name-691");
        try {
            item.moveTo(ValidationMilestoneStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationMilestoneStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("code-7", "name-691");
        item.setStatus(ValidationMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationMilestoneStatus.OPEN), "move");
    }
}
