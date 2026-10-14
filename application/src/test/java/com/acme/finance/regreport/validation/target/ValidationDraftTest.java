package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationDraftTest {
    @Test
    void startsInIdle() {
        ValidationDraft item = ValidationDrafts.newValidationDraft("code-931", "name-802");
        assertEquals(ValidationDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        ValidationDraft item = ValidationDrafts.newValidationDraft("code-931", "name-802");
        try {
            item.moveTo(ValidationDraftStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationDraftStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ValidationDraft item = ValidationDrafts.newValidationDraft("code-931", "name-802");
        item.setStatus(ValidationDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationDraftStatus.IDLE), "move");
    }
}
