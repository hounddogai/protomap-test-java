package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualPlanVersionForecastRequiredTitleRule rule = new ManualPlanVersionForecastRequiredTitleRule("manual plan version forecast needs this field");
        ManualPlanVersionForecast item = ManualPlanVersionForecasts.newManualPlanVersionForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
