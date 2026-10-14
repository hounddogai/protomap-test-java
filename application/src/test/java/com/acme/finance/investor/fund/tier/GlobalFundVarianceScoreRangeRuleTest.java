package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFundVarianceScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        GlobalFundVarianceScoreRangeRule rule = new GlobalFundVarianceScoreRangeRule(8.0, 1710.1);
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("x", "y");
        item.setScore(1711.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
