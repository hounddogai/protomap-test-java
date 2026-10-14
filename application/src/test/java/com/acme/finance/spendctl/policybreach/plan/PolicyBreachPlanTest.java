package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachPlanTest {
    @Test
    void startsInOpen() {
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("code-52", "name-76");
        assertEquals(PolicyBreachPlanStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("code-52", "name-76");
        try {
            item.moveTo(PolicyBreachPlanStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachPlanStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("code-52", "name-76");
        item.setStatus(PolicyBreachPlanStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachPlanStatus.OPEN), "move");
    }
}
