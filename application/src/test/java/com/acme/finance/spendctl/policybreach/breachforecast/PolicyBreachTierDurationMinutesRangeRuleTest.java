package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachTierDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PolicyBreachTierDurationMinutesRangeRule rule = new PolicyBreachTierDurationMinutesRangeRule(80, 255);
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("x", "y");
        item.setDurationMinutes(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
