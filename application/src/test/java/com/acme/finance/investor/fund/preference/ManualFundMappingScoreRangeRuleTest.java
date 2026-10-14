package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualFundMappingScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ManualFundMappingScoreRangeRule rule = new ManualFundMappingScoreRangeRule(3.8, 2833.6);
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("x", "y");
        item.setScore(2835.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
