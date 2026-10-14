package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedForecastVarianceRequiredCodeRule rule = new WeightedForecastVarianceRequiredCodeRule("weighted forecast variance needs this field");
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
