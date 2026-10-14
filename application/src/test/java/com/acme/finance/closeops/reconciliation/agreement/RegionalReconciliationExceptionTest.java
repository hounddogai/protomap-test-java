package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalReconciliationExceptionTest {
    @Test
    void startsInCreated() {
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("code-133", "name-624");
        assertEquals(RegionalReconciliationExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("code-133", "name-624");
        try {
            item.moveTo(RegionalReconciliationExceptionStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalReconciliationExceptionStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("code-133", "name-624");
        item.setStatus(RegionalReconciliationExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalReconciliationExceptionStatus.CREATED), "move");
    }
}
