package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationTargetTest {
    @Test
    void startsInCreated() {
        ValidationTarget item = ValidationTargets.newValidationTarget("code-201", "label-118");
        assertEquals(ValidationTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ValidationTarget item = ValidationTargets.newValidationTarget("code-201", "label-118");
        try {
            item.moveTo(ValidationTargetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationTargetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ValidationTarget item = ValidationTargets.newValidationTarget("code-201", "label-118");
        item.setStatus(ValidationTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationTargetStatus.CREATED), "move");
    }
}
