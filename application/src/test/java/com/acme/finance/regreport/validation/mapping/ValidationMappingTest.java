package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMappingTest {
    @Test
    void startsInRequested() {
        ValidationMapping item = ValidationMappings.newValidationMapping("code-160", "label-343");
        assertEquals(ValidationMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ValidationMapping item = ValidationMappings.newValidationMapping("code-160", "label-343");
        try {
            item.moveTo(ValidationMappingStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationMappingStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ValidationMapping item = ValidationMappings.newValidationMapping("code-160", "label-343");
        item.setStatus(ValidationMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationMappingStatus.REQUESTED), "move");
    }
}
