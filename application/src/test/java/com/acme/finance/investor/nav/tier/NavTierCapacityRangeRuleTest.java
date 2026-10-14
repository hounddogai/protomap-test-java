package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavTierCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        NavTierCapacityRangeRule rule = new NavTierCapacityRangeRule(120, 1000);
        NavTier item = NavTiers.newNavTier("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
