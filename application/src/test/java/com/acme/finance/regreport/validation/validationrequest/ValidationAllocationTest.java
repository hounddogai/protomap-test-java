package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationAllocationTest {
    @Test
    void startsInPlanned() {
        ValidationAllocation item = ValidationAllocations.newValidationAllocation("code-833", "label-791");
        assertEquals(ValidationAllocationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ValidationAllocation item = ValidationAllocations.newValidationAllocation("code-833", "label-791");
        try {
            item.moveTo(ValidationAllocationStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationAllocationStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ValidationAllocation item = ValidationAllocations.newValidationAllocation("code-833", "label-791");
        item.setStatus(ValidationAllocationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationAllocationStatus.PLANNED), "move");
    }
}
