package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledForecastGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledForecastGroupCodeLengthRule rule = new ScheduledForecastGroupCodeLengthRule(32);
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
