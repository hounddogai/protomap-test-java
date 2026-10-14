package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastAdjustmentRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        ForecastAdjustmentRequiredOwnerIdRule rule = new ForecastAdjustmentRequiredOwnerIdRule("forecast adjustment needs a value");
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
