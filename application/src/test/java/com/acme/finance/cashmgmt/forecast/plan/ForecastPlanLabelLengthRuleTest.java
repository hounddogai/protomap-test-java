package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastPlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ForecastPlanLabelLengthRule rule = new ForecastPlanLabelLengthRule(3600);
        ForecastPlan item = ForecastPlans.newForecastPlan("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
