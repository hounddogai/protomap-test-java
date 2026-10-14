package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFundVarianceQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        GlobalFundVarianceQuantityRangeRule rule = new GlobalFundVarianceQuantityRangeRule(3600, 3600);
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
