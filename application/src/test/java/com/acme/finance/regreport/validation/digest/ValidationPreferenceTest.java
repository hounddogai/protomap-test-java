package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationPreferenceTest {
    @Test
    void startsInProposed() {
        ValidationPreference item = ValidationPreferences.newValidationPreference("code-977", "label-428");
        assertEquals(ValidationPreferenceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ValidationPreference item = ValidationPreferences.newValidationPreference("code-977", "label-428");
        try {
            item.moveTo(ValidationPreferenceStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationPreferenceStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ValidationPreference item = ValidationPreferences.newValidationPreference("code-977", "label-428");
        item.setStatus(ValidationPreferenceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationPreferenceStatus.PROPOSED), "move");
    }
}
