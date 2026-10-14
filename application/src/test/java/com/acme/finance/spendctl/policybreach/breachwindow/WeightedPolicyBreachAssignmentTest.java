package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPolicyBreachAssignmentTest {
    @Test
    void startsInDraft() {
        WeightedPolicyBreachAssignment item = WeightedPolicyBreachAssignments.newWeightedPolicyBreachAssignment("code-910", "label-517");
        assertEquals(WeightedPolicyBreachAssignmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        WeightedPolicyBreachAssignment item = WeightedPolicyBreachAssignments.newWeightedPolicyBreachAssignment("code-910", "label-517");
        try {
            item.moveTo(WeightedPolicyBreachAssignmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPolicyBreachAssignmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedPolicyBreachAssignment item = WeightedPolicyBreachAssignments.newWeightedPolicyBreachAssignment("code-910", "label-517");
        item.setStatus(WeightedPolicyBreachAssignmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPolicyBreachAssignmentStatus.DRAFT), "move");
    }
}
