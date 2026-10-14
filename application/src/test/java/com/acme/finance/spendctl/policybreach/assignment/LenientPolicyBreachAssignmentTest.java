package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachAssignmentTest {
    @Test
    void startsInNew() {
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("code-351", "label-726");
        assertEquals(LenientPolicyBreachAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("code-351", "label-726");
        try {
            item.moveTo(LenientPolicyBreachAssignmentStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPolicyBreachAssignmentStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("code-351", "label-726");
        item.setStatus(LenientPolicyBreachAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPolicyBreachAssignmentStatus.NEW), "move");
    }
}
