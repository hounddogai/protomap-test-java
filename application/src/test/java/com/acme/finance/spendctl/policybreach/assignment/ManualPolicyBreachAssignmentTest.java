package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachAssignmentTest {
    @Test
    void startsInOpen() {
        ManualPolicyBreachAssignment item = ManualPolicyBreachAssignments.newManualPolicyBreachAssignment("code-575", "name-422");
        assertEquals(ManualPolicyBreachAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ManualPolicyBreachAssignment item = ManualPolicyBreachAssignments.newManualPolicyBreachAssignment("code-575", "name-422");
        try {
            item.moveTo(ManualPolicyBreachAssignmentStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPolicyBreachAssignmentStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualPolicyBreachAssignment item = ManualPolicyBreachAssignments.newManualPolicyBreachAssignment("code-575", "name-422");
        item.setStatus(ManualPolicyBreachAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPolicyBreachAssignmentStatus.OPEN), "move");
    }
}
