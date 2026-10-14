package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedForecastVarianceLabelLengthRule rule = new WeightedForecastVarianceLabelLengthRule(64);
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
