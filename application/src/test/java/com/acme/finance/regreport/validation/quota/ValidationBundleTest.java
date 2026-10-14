package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationBundleTest {
    @Test
    void startsInPlanned() {
        ValidationBundle item = ValidationBundles.newValidationBundle("code-775", "name-424");
        assertEquals(ValidationBundleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ValidationBundle item = ValidationBundles.newValidationBundle("code-775", "name-424");
        try {
            item.moveTo(ValidationBundleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationBundleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ValidationBundle item = ValidationBundles.newValidationBundle("code-775", "name-424");
        item.setStatus(ValidationBundleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationBundleStatus.PLANNED), "move");
    }
}
