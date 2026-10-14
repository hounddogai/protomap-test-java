package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalForecastGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalForecastGroupTitleLengthRule rule = new RegionalForecastGroupTitleLengthRule(80);
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
