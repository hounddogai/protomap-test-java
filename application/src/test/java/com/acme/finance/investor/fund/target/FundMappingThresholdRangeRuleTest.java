package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundMappingThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        FundMappingThresholdRangeRule rule = new FundMappingThresholdRangeRule(1.1, 3700.0);
        FundMapping item = FundMappings.newFundMapping("x", "y");
        item.setThreshold(3701.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
