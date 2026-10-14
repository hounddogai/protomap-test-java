package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualTemplateTest {
    @Test
    void startsInCreated() {
        AccrualTemplate item = AccrualTemplates.newAccrualTemplate("code-732", "name-309");
        assertEquals(AccrualTemplateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AccrualTemplate item = AccrualTemplates.newAccrualTemplate("code-732", "name-309");
        try {
            item.moveTo(AccrualTemplateStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualTemplateStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualTemplate item = AccrualTemplates.newAccrualTemplate("code-732", "name-309");
        item.setStatus(AccrualTemplateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualTemplateStatus.CREATED), "move");
    }
}
