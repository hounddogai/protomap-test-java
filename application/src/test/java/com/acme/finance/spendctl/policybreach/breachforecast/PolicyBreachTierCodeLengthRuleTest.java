package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachTierCodeLengthRule rule = new PolicyBreachTierCodeLengthRule(32);
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
