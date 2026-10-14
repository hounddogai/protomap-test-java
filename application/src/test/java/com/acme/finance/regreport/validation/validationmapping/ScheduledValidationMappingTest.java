package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationMappingTest {
    @Test
    void startsInRequested() {
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("code-259", "label-468");
        assertEquals(ScheduledValidationMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("code-259", "label-468");
        try {
            item.moveTo(ScheduledValidationMappingStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledValidationMappingStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("code-259", "label-468");
        item.setStatus(ScheduledValidationMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledValidationMappingStatus.REQUESTED), "move");
    }
}
