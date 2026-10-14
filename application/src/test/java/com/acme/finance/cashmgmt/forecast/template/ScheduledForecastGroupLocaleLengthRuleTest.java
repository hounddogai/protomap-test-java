package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledForecastGroupLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ScheduledForecastGroupLocaleLengthRule rule = new ScheduledForecastGroupLocaleLengthRule(86400);
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("x", "y");
        item.setLocale("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
