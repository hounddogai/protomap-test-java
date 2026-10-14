package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRollupTest {
    @Test
    void startsInIdle() {
        ValidationRollup item = ValidationRollups.newValidationRollup("code-138", "name-595");
        assertEquals(ValidationRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ValidationRollup item = ValidationRollups.newValidationRollup("code-138", "name-595");
        try {
            item.moveTo(ValidationRollupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationRollupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ValidationRollup item = ValidationRollups.newValidationRollup("code-138", "name-595");
        item.setStatus(ValidationRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationRollupStatus.IDLE), "move");
    }
}
