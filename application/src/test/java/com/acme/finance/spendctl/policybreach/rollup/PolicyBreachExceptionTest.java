package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachExceptionTest {
    @Test
    void startsInPlanned() {
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("code-370", "label-237");
        assertEquals(PolicyBreachExceptionStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("code-370", "label-237");
        try {
            item.moveTo(PolicyBreachExceptionStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachExceptionStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("code-370", "label-237");
        item.setStatus(PolicyBreachExceptionStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachExceptionStatus.PLANNED), "move");
    }
}
