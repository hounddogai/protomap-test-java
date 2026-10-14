package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAdjustmentSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ForecastAdjustmentSequenceRangeRule rule = new ForecastAdjustmentSequenceRangeRule(120, 86400);
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
