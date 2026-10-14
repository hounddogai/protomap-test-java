package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundTierCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        FundTierCeilingRangeRule rule = new FundTierCeilingRangeRule(0.7, 1484.0);
        FundTier item = FundTiers.newFundTier("x", "y");
        item.setCeiling(1485.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
