package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PolicyBreachRuleRequiredNameRule rule = new PolicyBreachRuleRequiredNameRule("policy breach rule needs this field");
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
