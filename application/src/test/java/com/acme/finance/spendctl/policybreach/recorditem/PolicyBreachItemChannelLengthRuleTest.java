package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachItemChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PolicyBreachItemChannelLengthRule rule = new PolicyBreachItemChannelLengthRule(86400);
        PolicyBreachItem item = PolicyBreachItems.newPolicyBreachItem("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
