package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFundVarianceWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        GlobalFundVarianceWindowDaysRangeRule rule = new GlobalFundVarianceWindowDaysRangeRule(64, 1000);
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
