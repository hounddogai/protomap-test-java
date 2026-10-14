package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachRuleCodeLengthRule rule = new PolicyBreachRuleCodeLengthRule(120);
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
