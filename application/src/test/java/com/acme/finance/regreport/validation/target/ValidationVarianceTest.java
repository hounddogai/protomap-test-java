package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationVarianceTest {
    @Test
    void startsInNew() {
        ValidationVariance item = ValidationVariances.newValidationVariance("code-183", "label-63");
        assertEquals(ValidationVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ValidationVariance item = ValidationVariances.newValidationVariance("code-183", "label-63");
        try {
            item.moveTo(ValidationVarianceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationVarianceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ValidationVariance item = ValidationVariances.newValidationVariance("code-183", "label-63");
        item.setStatus(ValidationVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationVarianceStatus.NEW), "move");
    }
}
