package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachTargetTest {
    @Test
    void startsInProposed() {
        PolicyBreachTarget item = PolicyBreachTargets.newPolicyBreachTarget("code-3", "name-282");
        assertEquals(PolicyBreachTargetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PolicyBreachTarget item = PolicyBreachTargets.newPolicyBreachTarget("code-3", "name-282");
        try {
            item.moveTo(PolicyBreachTargetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachTargetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PolicyBreachTarget item = PolicyBreachTargets.newPolicyBreachTarget("code-3", "name-282");
        item.setStatus(PolicyBreachTargetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachTargetStatus.PROPOSED), "move");
    }
}
