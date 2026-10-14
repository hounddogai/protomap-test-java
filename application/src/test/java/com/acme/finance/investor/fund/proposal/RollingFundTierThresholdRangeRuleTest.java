package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFundTierThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        RollingFundTierThresholdRangeRule rule = new RollingFundTierThresholdRangeRule(6.9, 3459.1);
        RollingFundTier item = RollingFundTiers.newRollingFundTier("x", "y");
        item.setThreshold(3460.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
