package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingForecastTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingForecastTargetCodeLengthRule rule = new RollingForecastTargetCodeLengthRule(120);
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
