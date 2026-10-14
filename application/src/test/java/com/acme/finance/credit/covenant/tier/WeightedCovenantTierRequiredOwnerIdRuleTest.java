package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCovenantTierRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        WeightedCovenantTierRequiredOwnerIdRule rule = new WeightedCovenantTierRequiredOwnerIdRule("weighted covenant tier needs this field");
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
