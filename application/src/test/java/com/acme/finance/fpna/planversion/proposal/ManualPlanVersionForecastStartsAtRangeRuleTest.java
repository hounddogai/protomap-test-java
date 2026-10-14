package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPlanVersionForecastStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ManualPlanVersionForecastStartsAtRangeRule rule = new ManualPlanVersionForecastStartsAtRangeRule(16, 86400);
        ManualPlanVersionForecast item = ManualPlanVersionForecasts.newManualPlanVersionForecast("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
