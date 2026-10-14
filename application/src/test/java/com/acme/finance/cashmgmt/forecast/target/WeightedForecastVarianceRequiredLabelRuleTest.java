package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedForecastVarianceRequiredLabelRule rule = new WeightedForecastVarianceRequiredLabelRule("weighted forecast variance needs an entry");
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
