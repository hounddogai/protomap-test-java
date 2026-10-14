package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationThresholdTest {
    @Test
    void startsInNew() {
        ValidationThreshold item = ValidationThresholds.newValidationThreshold("code-593", "label-381");
        assertEquals(ValidationThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ValidationThreshold item = ValidationThresholds.newValidationThreshold("code-593", "label-381");
        try {
            item.moveTo(ValidationThresholdStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationThresholdStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ValidationThreshold item = ValidationThresholds.newValidationThreshold("code-593", "label-381");
        item.setStatus(ValidationThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationThresholdStatus.NEW), "move");
    }
}
