package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundThresholdLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        FundThresholdLimitRangeRule rule = new FundThresholdLimitRangeRule(16, 64);
        FundThreshold item = FundThresholds.newFundThreshold("x", "y");
        item.setLimit(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
