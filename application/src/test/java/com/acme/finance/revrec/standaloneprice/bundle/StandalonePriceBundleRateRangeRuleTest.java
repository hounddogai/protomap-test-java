package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceBundleRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        StandalonePriceBundleRateRangeRule rule = new StandalonePriceBundleRateRangeRule(7.6, 4453.2);
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("x", "y");
        item.setRate(4454.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
