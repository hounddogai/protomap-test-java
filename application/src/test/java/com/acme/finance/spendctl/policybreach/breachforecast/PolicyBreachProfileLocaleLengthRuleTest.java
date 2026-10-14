package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachProfileLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        PolicyBreachProfileLocaleLengthRule rule = new PolicyBreachProfileLocaleLengthRule(86400);
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("x", "y");
        item.setLocale("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
