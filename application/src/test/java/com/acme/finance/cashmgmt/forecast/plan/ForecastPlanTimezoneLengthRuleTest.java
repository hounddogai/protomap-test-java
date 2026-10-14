package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastPlanTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        ForecastPlanTimezoneLengthRule rule = new ForecastPlanTimezoneLengthRule(64);
        ForecastPlan item = ForecastPlans.newForecastPlan("x", "y");
        item.setTimezone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
