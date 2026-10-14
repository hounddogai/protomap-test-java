package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFundTierMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        TieredFundTierMinimumRangeRule rule = new TieredFundTierMinimumRangeRule(1.0, 3855.0);
        TieredFundTier item = TieredFundTiers.newTieredFundTier("x", "y");
        item.setMinimum(3856.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
