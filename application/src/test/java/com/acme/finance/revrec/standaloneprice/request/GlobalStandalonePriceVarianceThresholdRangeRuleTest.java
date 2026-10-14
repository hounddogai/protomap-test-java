package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalStandalonePriceVarianceThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        GlobalStandalonePriceVarianceThresholdRangeRule rule = new GlobalStandalonePriceVarianceThresholdRangeRule(2.3, 1566.1);
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("x", "y");
        item.setThreshold(1567.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
