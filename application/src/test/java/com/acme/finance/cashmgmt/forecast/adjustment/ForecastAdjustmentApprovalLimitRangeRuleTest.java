package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAdjustmentApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        ForecastAdjustmentApprovalLimitRangeRule rule = new ForecastAdjustmentApprovalLimitRangeRule(9.3, 4142.3);
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("x", "y");
        item.setApprovalLimit(4143.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
