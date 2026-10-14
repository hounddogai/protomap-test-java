package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachProfileValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        PolicyBreachProfileValueDateRangeRule rule = new PolicyBreachProfileValueDateRangeRule(32, 64);
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("x", "y");
        item.setValueDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
