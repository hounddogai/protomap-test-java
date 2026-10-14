package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientValidationAdjustmentTest {
    @Test
    void startsInIdle() {
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("code-159", "name-421");
        assertEquals(LenientValidationAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("code-159", "name-421");
        try {
            item.moveTo(LenientValidationAdjustmentStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientValidationAdjustmentStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("code-159", "name-421");
        item.setStatus(LenientValidationAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientValidationAdjustmentStatus.IDLE), "move");
    }
}
