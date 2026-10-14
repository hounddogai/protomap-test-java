package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachItemRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PolicyBreachItemRequiredCodeRule rule = new PolicyBreachItemRequiredCodeRule("policy breach item needs a value");
        PolicyBreachItem item = PolicyBreachItems.newPolicyBreachItem("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
