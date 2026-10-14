package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationSlotTest {
    @Test
    void startsInRequested() {
        ValidationSlot item = ValidationSlots.newValidationSlot("code-872", "name-246");
        assertEquals(ValidationSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ValidationSlot item = ValidationSlots.newValidationSlot("code-872", "name-246");
        try {
            item.moveTo(ValidationSlotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationSlotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ValidationSlot item = ValidationSlots.newValidationSlot("code-872", "name-246");
        item.setStatus(ValidationSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationSlotStatus.REQUESTED), "move");
    }
}
