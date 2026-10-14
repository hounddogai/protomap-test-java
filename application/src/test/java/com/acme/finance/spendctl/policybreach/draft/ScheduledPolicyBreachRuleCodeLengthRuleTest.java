package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPolicyBreachRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledPolicyBreachRuleCodeLengthRule rule = new ScheduledPolicyBreachRuleCodeLengthRule(32);
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
