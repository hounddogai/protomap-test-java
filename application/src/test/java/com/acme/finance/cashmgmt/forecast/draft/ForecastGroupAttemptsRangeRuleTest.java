package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastGroupAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ForecastGroupAttemptsRangeRule rule = new ForecastGroupAttemptsRangeRule(32, 3600);
        ForecastGroup item = ForecastGroups.newForecastGroup("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
