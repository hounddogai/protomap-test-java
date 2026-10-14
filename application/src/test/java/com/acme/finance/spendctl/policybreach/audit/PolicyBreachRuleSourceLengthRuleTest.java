package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachRuleSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        PolicyBreachRuleSourceLengthRule rule = new PolicyBreachRuleSourceLengthRule(64);
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("x", "y");
        item.setSource("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
