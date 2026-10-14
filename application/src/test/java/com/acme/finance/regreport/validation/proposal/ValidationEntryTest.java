package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationEntryTest {
    @Test
    void startsInDraft() {
        ValidationEntry item = ValidationEntries.newValidationEntry("code-398", "label-224");
        assertEquals(ValidationEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ValidationEntry item = ValidationEntries.newValidationEntry("code-398", "label-224");
        try {
            item.moveTo(ValidationEntryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationEntryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ValidationEntry item = ValidationEntries.newValidationEntry("code-398", "label-224");
        item.setStatus(ValidationEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationEntryStatus.DRAFT), "move");
    }
}
