package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingForecastCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingForecastCycleTitleLengthRule rule = new RollingForecastCycleTitleLengthRule(3600);
        RollingForecastCycle item = RollingForecastCycles.newRollingForecastCycle("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
