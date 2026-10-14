package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalForecastGroupDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        RegionalForecastGroupDurationMinutesRangeRule rule = new RegionalForecastGroupDurationMinutesRangeRule(1000, 86400);
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
