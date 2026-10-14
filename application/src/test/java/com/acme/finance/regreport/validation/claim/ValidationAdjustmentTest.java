package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationAdjustmentTest {
    @Test
    void startsInRequested() {
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("code-803", "label-889");
        assertEquals(ValidationAdjustmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("code-803", "label-889");
        try {
            item.moveTo(ValidationAdjustmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationAdjustmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("code-803", "label-889");
        item.setStatus(ValidationAdjustmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationAdjustmentStatus.REQUESTED), "move");
    }
}
