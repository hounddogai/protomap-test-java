package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachRuleTest {
    @Test
    void startsInPlanned() {
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("code-536", "name-895");
        assertEquals(PolicyBreachRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("code-536", "name-895");
        try {
            item.moveTo(PolicyBreachRuleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachRuleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("code-536", "name-895");
        item.setStatus(PolicyBreachRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachRuleStatus.PLANNED), "move");
    }
}
