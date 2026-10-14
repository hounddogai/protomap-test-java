package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationExceptionTest {
    @Test
    void startsInPlanned() {
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("code-308", "label-89");
        assertEquals(ReconciliationExceptionStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("code-308", "label-89");
        try {
            item.moveTo(ReconciliationExceptionStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationExceptionStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("code-308", "label-89");
        item.setStatus(ReconciliationExceptionStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationExceptionStatus.PLANNED), "move");
    }
}
