package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAssignmentTest {
    @Test
    void startsInRequested() {
        PolicyBreachAssignment item = PolicyBreachAssignments.newPolicyBreachAssignment("code-132", "title-745");
        assertEquals(PolicyBreachAssignmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PolicyBreachAssignment item = PolicyBreachAssignments.newPolicyBreachAssignment("code-132", "title-745");
        try {
            item.moveTo(PolicyBreachAssignmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachAssignmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PolicyBreachAssignment item = PolicyBreachAssignments.newPolicyBreachAssignment("code-132", "title-745");
        item.setStatus(PolicyBreachAssignmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachAssignmentStatus.REQUESTED), "move");
    }
}
