package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCovenantTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedCovenantTierRequiredCodeRule rule = new WeightedCovenantTierRequiredCodeRule("weighted covenant tier needs an entry");
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
