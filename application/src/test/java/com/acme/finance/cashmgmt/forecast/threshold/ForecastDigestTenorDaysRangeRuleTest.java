package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastDigestTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ForecastDigestTenorDaysRangeRule rule = new ForecastDigestTenorDaysRangeRule(120, 1000);
        ForecastDigest item = ForecastDigests.newForecastDigest("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
