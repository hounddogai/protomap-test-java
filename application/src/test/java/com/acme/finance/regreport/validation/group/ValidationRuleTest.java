package com.acme.finance.regreport.validation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRuleTest {
    @Test
    void startsInNew() {
        ValidationRule item = ValidationRules.newValidationRule("code-739", "name-635");
        assertEquals(ValidationRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ValidationRule item = ValidationRules.newValidationRule("code-739", "name-635");
        try {
            item.moveTo(ValidationRuleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationRuleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ValidationRule item = ValidationRules.newValidationRule("code-739", "name-635");
        item.setStatus(ValidationRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationRuleStatus.NEW), "move");
    }
}
