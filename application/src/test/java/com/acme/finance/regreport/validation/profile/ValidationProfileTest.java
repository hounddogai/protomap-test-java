package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationProfileTest {
    @Test
    void startsInPlanned() {
        ValidationProfile item = ValidationProfiles.newValidationProfile("code-316", "name-458");
        assertEquals(ValidationProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ValidationProfile item = ValidationProfiles.newValidationProfile("code-316", "name-458");
        try {
            item.moveTo(ValidationProfileStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationProfileStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ValidationProfile item = ValidationProfiles.newValidationProfile("code-316", "name-458");
        item.setStatus(ValidationProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationProfileStatus.PLANNED), "move");
    }
}
