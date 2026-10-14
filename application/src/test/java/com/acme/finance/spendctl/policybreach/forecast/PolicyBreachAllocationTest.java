package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAllocationTest {
    @Test
    void startsInPlanned() {
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("code-54", "title-752");
        assertEquals(PolicyBreachAllocationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("code-54", "title-752");
        try {
            item.moveTo(PolicyBreachAllocationStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachAllocationStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("code-54", "title-752");
        item.setStatus(PolicyBreachAllocationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachAllocationStatus.PLANNED), "move");
    }
}
