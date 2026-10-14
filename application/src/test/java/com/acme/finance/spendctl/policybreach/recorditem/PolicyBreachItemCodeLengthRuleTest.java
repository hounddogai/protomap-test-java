package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachItemCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachItemCodeLengthRule rule = new PolicyBreachItemCodeLengthRule(80);
        PolicyBreachItem item = PolicyBreachItems.newPolicyBreachItem("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
