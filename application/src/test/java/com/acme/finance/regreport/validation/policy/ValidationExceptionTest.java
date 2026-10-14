package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationExceptionTest {
    @Test
    void startsInOpen() {
        ValidationException item = ValidationExceptions.newValidationException("code-809", "label-603");
        assertEquals(ValidationExceptionStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ValidationException item = ValidationExceptions.newValidationException("code-809", "label-603");
        try {
            item.moveTo(ValidationExceptionStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationExceptionStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ValidationException item = ValidationExceptions.newValidationException("code-809", "label-603");
        item.setStatus(ValidationExceptionStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationExceptionStatus.OPEN), "move");
    }
}
