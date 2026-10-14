package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastEstimateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ForecastEstimateRequiredTitleRule rule = new ForecastEstimateRequiredTitleRule("forecast estimate needs an entry");
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
