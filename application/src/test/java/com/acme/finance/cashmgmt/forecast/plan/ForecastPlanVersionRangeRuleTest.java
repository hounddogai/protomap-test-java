package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastPlanVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ForecastPlanVersionRangeRule rule = new ForecastPlanVersionRangeRule(64, 3600);
        ForecastPlan item = ForecastPlans.newForecastPlan("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
