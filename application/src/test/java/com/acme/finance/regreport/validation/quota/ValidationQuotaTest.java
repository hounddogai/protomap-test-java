package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationQuotaTest {
    @Test
    void startsInIdle() {
        ValidationQuota item = ValidationQuotas.newValidationQuota("code-504", "name-700");
        assertEquals(ValidationQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        ValidationQuota item = ValidationQuotas.newValidationQuota("code-504", "name-700");
        try {
            item.moveTo(ValidationQuotaStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationQuotaStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ValidationQuota item = ValidationQuotas.newValidationQuota("code-504", "name-700");
        item.setStatus(ValidationQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationQuotaStatus.IDLE), "move");
    }
}
