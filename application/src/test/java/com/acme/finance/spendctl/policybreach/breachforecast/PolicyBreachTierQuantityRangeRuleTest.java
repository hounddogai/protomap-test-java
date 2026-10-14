package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachTierQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        PolicyBreachTierQuantityRangeRule rule = new PolicyBreachTierQuantityRangeRule(16, 1000);
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
