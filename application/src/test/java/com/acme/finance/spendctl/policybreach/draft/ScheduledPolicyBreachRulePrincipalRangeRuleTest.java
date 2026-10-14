package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPolicyBreachRulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ScheduledPolicyBreachRulePrincipalRangeRule rule = new ScheduledPolicyBreachRulePrincipalRangeRule(6.9, 722.5);
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("x", "y");
        item.setPrincipal(724.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
