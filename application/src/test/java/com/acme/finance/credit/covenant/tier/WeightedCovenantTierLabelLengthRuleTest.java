package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCovenantTierLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedCovenantTierLabelLengthRule rule = new WeightedCovenantTierLabelLengthRule(80);
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
