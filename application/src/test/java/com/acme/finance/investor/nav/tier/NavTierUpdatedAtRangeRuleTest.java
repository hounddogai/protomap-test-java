package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavTierUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        NavTierUpdatedAtRangeRule rule = new NavTierUpdatedAtRangeRule(255, 1000);
        NavTier item = NavTiers.newNavTier("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
