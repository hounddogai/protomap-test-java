package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastDigestTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ForecastDigestTaxRateRangeRule rule = new ForecastDigestTaxRateRangeRule(2.9, 4391.1);
        ForecastDigest item = ForecastDigests.newForecastDigest("x", "y");
        item.setTaxRate(4392.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
