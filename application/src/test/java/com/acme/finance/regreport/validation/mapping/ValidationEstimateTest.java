package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationEstimateTest {
    @Test
    void startsInProposed() {
        ValidationEstimate item = ValidationEstimates.newValidationEstimate("code-415", "name-875");
        assertEquals(ValidationEstimateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ValidationEstimate item = ValidationEstimates.newValidationEstimate("code-415", "name-875");
        try {
            item.moveTo(ValidationEstimateStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationEstimateStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ValidationEstimate item = ValidationEstimates.newValidationEstimate("code-415", "name-875");
        item.setStatus(ValidationEstimateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationEstimateStatus.PROPOSED), "move");
    }
}
