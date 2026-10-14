package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationScheduleTest {
    @Test
    void startsInProposed() {
        ValidationSchedule item = ValidationSchedules.newValidationSchedule("code-42", "label-366");
        assertEquals(ValidationScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        ValidationSchedule item = ValidationSchedules.newValidationSchedule("code-42", "label-366");
        try {
            item.moveTo(ValidationScheduleStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationScheduleStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ValidationSchedule item = ValidationSchedules.newValidationSchedule("code-42", "label-366");
        item.setStatus(ValidationScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationScheduleStatus.PROPOSED), "move");
    }
}
