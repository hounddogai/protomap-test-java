package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPolicyBreachRuleCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ScheduledPolicyBreachRuleCostCenterLengthRule rule = new ScheduledPolicyBreachRuleCostCenterLengthRule(3600);
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
