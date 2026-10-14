package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingForecastCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingForecastCycleRequiredCodeRule rule = new RollingForecastCycleRequiredCodeRule("rolling forecast cycle needs a value");
        RollingForecastCycle item = RollingForecastCycles.newRollingForecastCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
