package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastVarianceCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ForecastVarianceCapacityRangeRule rule = new ForecastVarianceCapacityRangeRule(16, 120);
        ForecastVariance item = ForecastVariances.newForecastVariance("x", "y");
        item.setCapacity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
