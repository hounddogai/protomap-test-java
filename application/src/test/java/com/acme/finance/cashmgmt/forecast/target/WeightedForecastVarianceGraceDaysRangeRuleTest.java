package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastVarianceGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        WeightedForecastVarianceGraceDaysRangeRule rule = new WeightedForecastVarianceGraceDaysRangeRule(64, 1000);
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
