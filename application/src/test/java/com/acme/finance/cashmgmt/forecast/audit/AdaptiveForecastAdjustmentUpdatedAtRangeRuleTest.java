package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveForecastAdjustmentUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        AdaptiveForecastAdjustmentUpdatedAtRangeRule rule = new AdaptiveForecastAdjustmentUpdatedAtRangeRule(120, 1000);
        AdaptiveForecastAdjustment item = AdaptiveForecastAdjustments.newAdaptiveForecastAdjustment("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
