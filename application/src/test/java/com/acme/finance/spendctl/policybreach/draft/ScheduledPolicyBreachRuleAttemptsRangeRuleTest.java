package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPolicyBreachRuleAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ScheduledPolicyBreachRuleAttemptsRangeRule rule = new ScheduledPolicyBreachRuleAttemptsRangeRule(1000, 1000);
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
