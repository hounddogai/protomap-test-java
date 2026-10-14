package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPolicyBreachRuleTest {
    @Test
    void startsInPlanned() {
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("code-340", "label-120");
        assertEquals(ScheduledPolicyBreachRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("code-340", "label-120");
        try {
            item.moveTo(ScheduledPolicyBreachRuleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPolicyBreachRuleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("code-340", "label-120");
        item.setStatus(ScheduledPolicyBreachRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPolicyBreachRuleStatus.PLANNED), "move");
    }
}
